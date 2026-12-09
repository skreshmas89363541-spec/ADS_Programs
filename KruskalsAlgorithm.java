
import java.util.*;

class KruskalsAlgorithm {

    static class Edge {
        int src, dest, weight;

        Edge(int s, int d, int w) {
            src = s;
            dest = d;
            weight = w;
        }
    }

    static int find(int parent[], int i) {
        if (parent[i] != i)
            parent[i] = find(parent, parent[i]);

        return parent[i];
    }

    static void union(int parent[], int rank[],
                      int x, int y) {

        int rootX = find(parent, x);
        int rootY = find(parent, y);

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }

    public static void main(String args[]) {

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

            if (s < 0 || s >= v || d < 0 || d >= v || s == d) {
                System.out.println("Invalid edge.");
                sc.close();
                return;
            }

            edges[i] = new Edge(s, d, w);
        }

        Arrays.sort(edges,
            (a, b) -> Integer.compare(a.weight, b.weight));

        int parent[] = new int[v];
        int rank[] = new int[v];

        for (int i = 0; i < v; i++) {
            parent[i] = i;
        }

        int totalCost = 0;
        int count = 0;

        System.out.println("\nMinimum Spanning Tree:");

        for (int i = 0; i < e && count < v - 1; i++) {

            Edge edge = edges[i];

            int x = find(parent, edge.src);
            int y = find(parent, edge.dest);

            if (x != y) {

                System.out.println(
                    edge.src + " - " + edge.dest
                    + " : " + edge.weight
                );

                totalCost += edge.weight;

                union(parent, rank, x, y);

                count++;
            }
        }

        if (count != v - 1) {
            System.out.println("MST does not exist. Graph is disconnected.");
        } else {
            System.out.println("Minimum Cost: " + totalCost);
        }

        sc.close();
    }
}
