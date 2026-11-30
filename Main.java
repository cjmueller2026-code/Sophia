import java.util.Scanner;
import java.util.Locale;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int totalHits = 0;
        int totalAtBats = 0;
        System.out.println("Baseball Batting Average Tracker");
        // Ask how many games the player wants to record.
        int games = readNumber(input, "Number of games", 1, 100);
        // Collect the official at-bats and hits for each game.
        for (int game = 1; game <= games; game++) {
            System.out.println("Game " + game);
            int atBats = readNumber(input, "At-bats", 0, 20);
            int hits = readNumber(input, "Hits", 0, atBats);
            totalAtBats += atBats;
            totalHits += hits;
        }
        // Show the combined totals and batting average.
        System.out.println("Total at-bats: " + totalAtBats);
        System.out.println("Total hits: " + totalHits);
        // An average cannot be calculated without any at-bats.
        if (totalAtBats == 0) {
            System.out.println("Batting average: N/A");
        } else {
            double average = (double) totalHits / totalAtBats;
            System.out.printf(Locale.US,
                    "Batting average: %.3f%n", average);
        }
        input.close();
    }
    // Keep asking until the user enters a whole number in range.
    private static int readNumber(Scanner input, String label,
                                  int min, int max) {
        while (true) {
            System.out.print(label + " (" + min + "-" + max + "): ");
            try {
                int value = Integer.parseInt(input.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println(
                    "Number is outside the allowed range.");
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}
