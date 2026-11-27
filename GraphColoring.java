
import java.util.Scanner;

class GraphColoring {

    int vertices;
    int colors;
    int[][] graph;
    int[] color;

    GraphColoring(int v, int m) {
        vertices = v;
        colors = m;
        graph = new int[v][v];
        color = new int[v];
    }

    boolean isSafe(int vertex, int c) {

        for (int i = 0; i < vertices; i++) {

            if (graph[vertex][i] == 1 &&
                color[i] == c) {
                return false;
            }
        }

        return true;
    }

    boolean solve(int vertex) {

        if (vertex == vertices)
            return true;

        for (int c = 1; c <= colors; c++) {

            if (isSafe(vertex, c)) {

                color[vertex] = c;

                if (solve(vertex + 1))
                    return true;

                color[vertex] = 0;
            }
        }

        return false;
    }

    void display() {

        System.out.println("Vertex Colors:");

        for (int i = 0; i < vertices; i++) {
            System.out.println(
                "Vertex " + i + " : Color " + color[i]
            );
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        System.out.print("Enter number of colors: ");
        int m = sc.nextInt();

        if (v < 1 || e < 0 || m < 1) {
            System.out.println("Invalid input.");
            sc.close();
            return;
        }

        GraphColoring obj = new GraphColoring(v, m);

        System.out.println("Enter edges (0-based vertices):");

        for (int i = 0; i < e; i++) {

            int u = sc.nextInt();
            int w = sc.nextInt();

            if (u < 0 || u >= v || w < 0 || w >= v ||
                u == w) {
                System.out.println("Invalid edge.");
                sc.close();
                return;
            }

            obj.graph[u][w] = 1;
            obj.graph[w][u] = 1;
        }

        if (obj.solve(0)) {
            System.out.println("Graph can be colored.");
            obj.display();
        } else {
            System.out.println("No valid coloring possible.");
        }

        sc.close();
    }
}
