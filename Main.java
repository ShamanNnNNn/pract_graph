//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int n = 5;
        boolean[][] graph = new boolean[n][n];

        graph[0][1] = true;
        graph[0][2] = true;
        graph[1][3] = true;
        graph[1][4] = true;

        for (int i = 0; i < n; i++) {
            graph[i][i] = true;
        }

        System.out.println("Алгоритм Уоршалла для транзитивного");
        System.out.println("Исходный граф: 0→1, 0→2, 1→3, 1→4");
        System.out.println();

        boolean[][] result = WarshallAlgorithm.warshall(graph);

        System.out.println("Финальная матрица достижимости");
        WarshallAlgorithm.printMatrix(result);

        System.out.println("\nАнализ достижимости");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (result[i][j] && i != j) {
                    System.out.println("Вершина " + i + " достигает вершину " + j);
                }
            }
        }
        boolean[][] finalClosure = {
                {true,  true,  true,  true,  true},
                {false, true,  true,  true,  true},
                {false, false, true,  false, false},
                {false, false, false, true,  false},
                {false, false, false, false, true}
        };

        TransitiveClosureAnalysis.analyzeClosure(finalClosure);
    }
}