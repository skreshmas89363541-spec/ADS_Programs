
import java.util.Scanner;

class StrassenMatrix {

    static int[][] multiply(int[][] A, int[][] B) {

        int n = A.length;
        int[][] C = new int[n][n];

        if (n == 1) {
            C[0][0] = A[0][0] * B[0][0];
            return C;
        }

        int mid = n / 2;

        int[][] A11 = new int[mid][mid];
        int[][] A12 = new int[mid][mid];
        int[][] A21 = new int[mid][mid];
        int[][] A22 = new int[mid][mid];

        int[][] B11 = new int[mid][mid];
        int[][] B12 = new int[mid][mid];
        int[][] B21 = new int[mid][mid];
        int[][] B22 = new int[mid][mid];

        split(A, A11, 0, 0);
        split(A, A12, 0, mid);
        split(A, A21, mid, 0);
        split(A, A22, mid, mid);

        split(B, B11, 0, 0);
        split(B, B12, 0, mid);
        split(B, B21, mid, 0);
        split(B, B22, mid, mid);

        int[][] M1 = multiply(add(A11, A22), add(B11, B22));
        int[][] M2 = multiply(add(A21, A22), B11);
        int[][] M3 = multiply(A11, subtract(B12, B22));
        int[][] M4 = multiply(A22, subtract(B21, B11));
        int[][] M5 = multiply(add(A11, A12), B22);
        int[][] M6 = multiply(subtract(A21, A11), add(B11, B12));
        int[][] M7 = multiply(subtract(A12, A22), add(B21, B22));

        int[][] C11 = add(subtract(add(M1, M4), M5), M7);
        int[][] C12 = add(M3, M5);
        int[][] C21 = add(M2, M4);
        int[][] C22 = add(subtract(add(M1, M3), M2), M6);

        join(C11, C, 0, 0);
        join(C12, C, 0, mid);
        join(C21, C, mid, 0);
        join(C22, C, mid, mid);

        return C;
    }

    static int[][] add(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                C[i][j] = A[i][j] + B[i][j];

        return C;
    }

    static int[][] subtract(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                C[i][j] = A[i][j] - B[i][j];

        return C;
    }

    static void split(int[][] P, int[][] C, int row, int col) {
        int n = C.length;

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                C[i][j] = P[i + row][j + col];
    }

    static void join(int[][] P, int[][] C, int row, int col) {
        int n = P.length;

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                C[i + row][j + col] = P[i][j];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix size (power of 2): ");
        int n = sc.nextInt();

        if (n <= 0 || (n & (n - 1)) != 0) {
            System.out.println("Size must be a positive power of 2.");
            sc.close();
            return;
        }

        int[][] A = new int[n][n];
        int[][] B = new int[n][n];

        System.out.println("Enter first matrix:");

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                A[i][j] = sc.nextInt();

        System.out.println("Enter second matrix:");

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                B[i][j] = sc.nextInt();

        int[][] C = multiply(A, B);

        System.out.println("Result matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(C[i][j] + " ");

            System.out.println();
        }

        sc.close();
    }
}
