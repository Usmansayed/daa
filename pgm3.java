import java.util.*;

public class pgm3 {
    static final int INF = 99;
    void floydWarshall(int[][] graph, int V){
        int[][] dist = new int[V][V];
        for (int i=0;i<V;i++) for (int j=0;j<V;j++) dist[i][j]=graph[i][j];
        for (int k=0;k<V;k++) for (int i=0;i<V;i++) for (int j=0;j<V;j++) if (dist[i][k]!=INF && dist[k][j]!=INF && dist[i][j] > dist[i][k]+dist[k][j]) dist[i][j]=dist[i][k]+dist[k][j];
        printSolution(dist,V);
    }
    void printSolution(int[][] dist,int V){ System.out.println("\nShortest Distance Matrix:"); for (int i=0;i<V;i++){ for (int j=0;j<V;j++){ if (dist[i][j]==INF) System.out.print("INF "); else System.out.print(dist[i][j]+"\t"); } System.out.println(); } }
    public static void main(String[] args){ Scanner sc=new Scanner(System.in); System.out.print("Enter number of vertices: "); int n=sc.nextInt(); int arr[][]=new int[n][n]; System.out.println("Enter adjacency matrix:"); for (int i=0;i<n;i++) for (int j=0;j<n;j++) arr[i][j]=sc.nextInt(); pgm3 obj=new pgm3(); long start=System.nanoTime(); obj.floydWarshall(arr,n); long end=System.nanoTime(); System.out.println("\nExecution Time: "+(end-start)+" ns"); System.out.println("\nTime Complexity: O(n³)"); System.out.println("Space Complexity: O(n²)"); sc.close(); }
}
