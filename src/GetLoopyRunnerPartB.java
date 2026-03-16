public class GetLoopyRunnerPartB {
    public static void main(String[] args) {
        System.out.println("Task 5 (growing triangle):");
        task5();

        System.out.println("\nTask 6 (shrinking triangle):");
        task6();

        System.out.println("\nTask 7 (5x5 square):");
        task7();
    }

    // Task 5:
    // *
    // * *
    // * * *
    // * * * *
    // * * * * *
    public static void task5() {
        int n = 5;
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*" + (col < row ? " " : ""));
            }
            System.out.println();
        }
    }

    // Task 6:
    // * * * * *
    // * * * *
    // * * *
    // * *
    // *
    public static void task6() {
        int n = 5;
        for (int row = n; row >= 1; row--) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*" + (col < row ? " " : ""));
            }
            System.out.println();
        }
    }

    // Task 7:
    // * * * * *
    // * * * * *
    // * * * * *
    // * * * * *
    // * * * * *
    public static void task7() {
        int n = 5;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                System.out.print("*" + (col < n - 1 ? " " : ""));
            }
            System.out.println();
        }
    }
}