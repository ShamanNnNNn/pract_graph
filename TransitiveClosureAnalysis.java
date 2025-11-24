public class TransitiveClosureAnalysis {

    public static void analyzeClosure(boolean[][] closure) {
        int n = closure.length;

        System.out.println("Анализ транзитивного замыкания");

        System.out.println("\n1. Множества достижимых вершин:");
        for (int i = 0; i < n; i++) {
            System.out.print("Вершина " + i + " достигает: {");
            boolean first = true;
            for (int j = 0; j < n; j++) {
                if (closure[i][j]) {
                    if (!first) System.out.print(", ");
                    System.out.print(j);
                    first = false;
                }
            }
            System.out.println("}");
        }

        System.out.println("\n2. Анализ новых транзитивных рёбер:");

        boolean[][] original = new boolean[n][n];
        original[0][1] = true;
        original[0][2] = true;
        original[1][3] = true;
        original[1][4] = true;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (closure[i][j] && !original[i][j] && i != j) {
                    System.out.println("НОВОЕ РЕБРО: " + i + " → " + j);
                    findIntermediatePath(closure, i, j);
                }
            }
        }
    }

    public static void findIntermediatePath(boolean[][] closure, int from, int to) {
        int n = closure.length;
        System.out.print("Возможный путь: " + from);

        for (int k = 0; k < n; k++) {
            if (k != from && k != to && closure[from][k] && closure[k][to]) {
                System.out.println(" → " + k + " → " + to);
                return;
            }
        }
        System.out.println(" → ... → " + to);
    }
}