import java.util.*;

public class pgm8 {

    static int tspBruteForce(int[][] dist, int n) {
        List<Integer> verts = new ArrayList<>();
        for (int i = 1; i < n; i++) verts.add(i);
        int best = Integer.MAX_VALUE;
        // try all permutations of verts
        do {
            int cost = 0;
            int prev = 0;
            for (int v : verts) {
                cost += dist[prev][v];
                prev = v;
            }
            cost += dist[prev][0]; // return to start
            best = Math.min(best, cost);
        } while (nextPermutation(verts));
        return best;
    }

    static boolean nextPermutation(List<Integer> a) {
        int n = a.size();
        int i = n - 2;
        while (i >= 0 && a.get(i) >= a.get(i + 1)) i--;
        if (i < 0) return false;
        int j = n - 1;
        while (a.get(j) <= a.get(i)) j--;
        Collections.swap(a, i, j);
        Collections.reverse(a.subList(i + 1, n));
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of cities: ");
        int n = sc.nextInt();
        int[][] dist = new int[n][n];
        System.out.println("Enter distance matrix:");
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) dist[i][j] = sc.nextInt();
        int best = tspBruteForce(dist, n);
        System.out.println("Minimum tour cost = " + best);
        sc.close();
    }
}
