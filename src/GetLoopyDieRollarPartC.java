import java.util.Random;
import java.util.Scanner;

public class GetLoopyDieRollarPartC {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        boolean keepPlaying = true;

        while (keepPlaying) {

            System.out.println("Rolling three dice until a triple occurs...");
            System.out.printf("%-6s %-6s %-6s %-6s %-6s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("------------------------------------------------");

            int rollCount = 0;
            boolean gotTriple = false;

            while (!gotTriple) {
                rollCount++;

                int d1 = rnd.nextInt(6) + 1;
                int d2 = rnd.nextInt(6) + 1;
                int d3 = rnd.nextInt(6) + 1;
                int sum = d1 + d2 + d3;

                // Print formatted row
                System.out.printf("%-6d %-6d %-6d %-6d %-6d%n", rollCount, d1, d2, d3, sum);

                // Check for triple
                if (d1 == d2 && d2 == d3) {
                    gotTriple = true;
                }
            }

            System.out.println("You got a TRIPLE in " + rollCount + " rolls!");

            System.out.print("Play again? (Y/N): ");
            String input = in.nextLine().trim();

            if (input.isEmpty()) {
                keepPlaying = false;
            } else {
                char c = Character.toUpperCase(input.charAt(0));
                keepPlaying = (c == 'Y');
            }

            System.out.println();
        }

        System.out.println("Thanks for playing DieRollar!");
        in.close();
    }
}