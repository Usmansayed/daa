import java.util.*;

public class SubsetSum {

    // Returns true if there is a subset of set[] with sum equal to target
    static boolean isSubsetSum(int set[], int n, int target) {
        boolean dp[][] = new boolean[n + 1][target + 1];

        for (int i = 0; i <= n; i++)
            dp[i][0] = true;

        for (int i = 1; i <= n; i++) {
            for (int sum = 1; sum <= target; sum++) {
                if (set[i - 1] > sum)
                    dp[i][sum] = dp[i - 1][sum];
                else
                    dp[i][sum] = dp[i - 1][sum] || dp[i - 1][sum - set[i - 1]];
            }
        }

        return dp[n][target];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] set = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) set[i] = sc.nextInt();
        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        if (isSubsetSum(set, n, target))
            System.out.println("Subset with given sum exists");
        else
            System.out.println("No subset with given sum");

        sc.close();
    }
}
