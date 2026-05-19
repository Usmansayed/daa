import java.util.*;

class Edge implements Comparable<Edge> {

    int source, destination, weight;

    Edge(int s, int d, int w) {
        source = s;
        destination = d;
        weight = w;
    }

    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}


class DisjointSet {

    int parent[];

    DisjointSet(int n) {

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    void union(int x, int y) {

        int px = find(x);
        int py = find(y);

        parent[px] = py;
    }
}


public class pgm1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int E = sc.nextInt();


        ArrayList<Edge> edges = new ArrayList<>();


        System.out.println("Enter source destination weight:");

        for (int i = 0; i < E; i++) {

            int s = sc.nextInt();
            int d = sc.nextInt();
            int w = sc.nextInt();

            edges.add(new Edge(s, d, w));
        }



        Collections.sort(edges);



        // Create disjoint set for cycle detection
        DisjointSet ds = new DisjointSet(V);

        int totalCost = 0;

        int edgeCount = 0;


        System.out.println("\nMinimum Spanning Tree:\n");



        for (Edge edge : edges) {

            int ps = ds.find(edge.source);

            int pd = ds.find(edge.destination);



            if (ps != pd) {


                ds.union(ps, pd);



                System.out.println(
                        edge.source + " --> " +
                        edge.destination +
                        " Cost: " + edge.weight);



                totalCost += edge.weight;



                edgeCount++;



                if (edgeCount == V - 1) {
                    break;
                }
                
            }
        }

        System.out.println("\nMinimum Total Cost = " + totalCost);

        sc.close();
    }
}
