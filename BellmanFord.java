
import java.util.Scanner;
import java.util.Arrays;

class BellmanFord {

    static class Edge {
        int src, dest, weight;

        Edge(int s, int d, int w) {
            src = s;
            dest = d;
            weight = w;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        if (v <= 0 || e < 0) {
            System.out.println("Invalid input.");
            sc.close();
            return;
        }

        Edge edges[] = new Edge[e];

        for (int i = 0; i < e; i++) {

            System.out.println("Enter source, destination and weight:");

            int s = sc.nextInt();
            int d = sc.nextInt();
            int w = sc.nextInt();

            if (s < 0 || s >= v || d < 0 || d >= v) {
                System.out.println("Invalid edge.");
                sc.close();
                return;
            }

            edges[i] = new Edge(s, d, w);
        }

        System.out.print("Enter source vertex: ");
        int source = sc.nextInt();

        if (source < 0 || source >= v) {
            System.out.println("Invalid source.");
            sc.close();
            return;
        }

        int dist[] = new int[v];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        // Relax all edges V-1 times
        for (int i = 1; i < v; i++) {

            boolean updated = false;

            for (Edge edge : edges) {

                if (dist[edge.src] != Integer.MAX_VALUE &&
                    (long) dist[edge.src] + edge.weight < dist[edge.dest]) {

                    dist[edge.dest] =
                        dist[edge.src] + edge.weight;

                    updated = true;
                }
            }

            if (!updated)
                break;
        }

        // Check for negative weight cycle
        for (Edge edge : edges) {

            if (dist[edge.src] != Integer.MAX_VALUE &&
                (long) dist[edge.src] + edge.weight < dist[edge.dest]) {

                System.out.println(
                    "Graph contains a negative weight cycle."
                );

                sc.close();
                return;
            }
        }

        System.out.println("\nVertex\tDistance from Source");

        for (int i = 0; i < v; i++) {

            if (dist[i] == Integer.MAX_VALUE)
                System.out.println(i + "\tUnreachable");
            else
                System.out.println(i + "\t" + dist[i]);
        }

        sc.close();
    }
}
