import java.util.*;

public class pgm4 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of items: "); int n=sc.nextInt(); int[] weight=new int[n], value=new int[n]; System.out.println("Enter weights:"); for (int i=0;i<n;i++) weight[i]=sc.nextInt(); System.out.println("Enter values:"); for (int i=0;i<n;i++) value[i]=sc.nextInt(); System.out.print("Enter knapsack capacity: "); int W=sc.nextInt(); int[][] dp=new int[n+1][W+1]; for (int i=1;i<=n;i++){ for (int w=1;w<=W;w++){ dp[i][w]=dp[i-1][w]; if (weight[i-1]<=w) dp[i][w]=Math.max(dp[i][w], value[i-1]+dp[i-1][w-weight[i-1]]); } } System.out.println("Maximum value = "+dp[n][W]); System.out.println("Selected items:"); int w=W; for (int i=n;i>0;i--){ if (dp[i][w]!=dp[i-1][w]){ System.out.println("Item "+i+" Weight: "+weight[i-1]+" Value: "+value[i-1]); w=w-weight[i-1]; } } sc.close(); }
}
