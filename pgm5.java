import java.util.*;

public class pgm5 {
    static class Edge{ int src,dest,weight; Edge(int s,int d,int w){src=s;dest=d;weight=w;} }
    public static void bellmanFord(Edge[] edges,int V,int E,int source){ int[] dist=new int[V]; for(int i=0;i<V;i++) dist[i]=Integer.MAX_VALUE; dist[source]=0; for(int i=1;i<V;i++) for(int j=0;j<E;j++){ int u=edges[j].src, v=edges[j].dest, w=edges[j].weight; if(dist[u]!=Integer.MAX_VALUE && dist[u]+w<dist[v]) dist[v]=dist[u]+w; } for(int j=0;j<E;j++){ int u=edges[j].src, v=edges[j].dest, w=edges[j].weight; if(dist[u]!=Integer.MAX_VALUE && dist[u]+w<dist[v]){ System.out.println("Negative Weight Cycle Detected"); return; } } System.out.println("Vertex\tDistance from Source"); for(int i=0;i<V;i++) System.out.println(i+"\t"+dist[i]); }
    public static void main(String[] args){ Scanner sc=new Scanner(System.in); System.out.print("Enter number of vertices: "); int V=sc.nextInt(); System.out.print("Enter number of edges: "); int E=sc.nextInt(); Edge[] edges=new Edge[E]; System.out.println("Enter source, destination and weight:"); for(int i=0;i<E;i++){ int s=sc.nextInt(), d=sc.nextInt(), w=sc.nextInt(); edges[i]=new Edge(s,d,w); } System.out.print("Enter source vertex: "); int source=sc.nextInt(); bellmanFord(edges,V,E,source); sc.close(); }
}
