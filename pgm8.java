import java.util.*;

public class TSP {

    static int n;

    // Function to find minimum cost
    static int tsp(int[][] graph, boolean[] visited,
                   int currPos, int count,
                   int cost, int ans) {

        if (count == n && graph[currPos][0] > 0) {
            ans = Math.min(ans, cost + graph[currPos][0]);
            return ans;
        }

        for (int i = 0; i < n; i++) {

            if (!visited[i] && graph[currPos][i] > 0) {

                visited[i] = true;

                ans = tsp(graph, visited, i,
                          count + 1,
                          cost + graph[currPos][i],
                          ans);

                visited[i] = false;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of cities: ");
        n = sc.nextInt();

        int[][] graph = new int[n][n];

        System.out.println("Enter cost matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        boolean[] visited = new boolean[n];
        visited[0] = true;

        int ans = tsp(graph, visited, 0,
                      1, 0, Integer.MAX_VALUE);

        System.out.println("Minimum delivery cost = " + ans);
    }
}
