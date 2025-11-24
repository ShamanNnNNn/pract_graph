import java.util.Arrays;

public class WarshallAlgorithm {

    public static boolean[][] warshall(boolean[][] graph) {
        int n = graph.length;
        boolean[][] closure = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            System.arraycopy(graph[i], 0, closure[i], 0, n);
        }

        System.out.println("Начальная матрица");
        printMatrix(closure);
        System.out.println();

        for (int k = 0; k < n; k++) {
            boolean[][] newClosure = new boolean[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    newClosure[i][j] = closure[i][j] || (closure[i][k] && closure[k][j]);
                }
            }

            closure = newClosure;

            System.out.println("После итерации k = " + k + ":");
            printMatrix(closure);
            System.out.println();
        }

        return closure;
    }

    public static void printMatrix(boolean[][] matrix) {
        int n = matrix.length;

        System.out.print("   ");
        for (int i = 0; i < n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] ? "1 " : "0 ");
            }
            System.out.println();
        }
    }
}