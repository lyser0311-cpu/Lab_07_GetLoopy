public class GetLoopyRunnerpartA {
    public static void main(String[] args) {
        System.out.println("Task 1 (0 to 30 by 1):");
        task1();

        System.out.println("\nTask 2 (30 to 0 by 1):");
        task2();

        System.out.println("\nTask 3 (0 to 18 by 3):");
        task3();

        System.out.println("\nTask 4 (10 to 0 by 2):");
        task4();
    }

    // Task 1: Count up by 1 from 0 to 30 (single line, spaces between numbers)
    public static void task1() {
        for (int i = 0; i <= 30; i++) {
            System.out.print(i + (i < 30 ? " " : ""));
        }
        System.out.println(); // end line
    }

    // Task 2: Count down by 1 from 30 to 0 (single line, spaces between numbers)
    public static void task2() {
        for (int i = 30; i >= 0; i--) {
            System.out.print(i + (i > 0 ? " " : ""));
        }
        System.out.println();
    }

    // Task 3: Count up by 3 from 0 to 18 (single line, spaces between numbers)
    public static void task3() {
        for (int i = 0; i <= 18; i += 3) {
            System.out.print(i + (i < 18 ? " " : ""));
        }
        System.out.println();
    }

    // Task 4: Count down by 2 from 10 to 0 (single line, spaces between numbers)
    public static void task4() {
        for (int i = 10; i >= 0; i -= 2) {
            System.out.print(i + (i > 0 ? " " : ""));
        }
        System.out.println();
    }
}