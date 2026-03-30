import java.util.Scanner;

public class Pattern {

    public static void invertedPattern(String symbol, int rows) {
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(symbol + " ");
            }
            System.out.println();
        }
    }

    public static void fullPyramid(String symbol, int rows) {
        for (int i = 1; i <= rows; i++) {

            // spaces
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }

            // symbols
            for (int j = 1; j <= i; j++) {
                System.out.print(symbol + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Pattern Generator =====");

        System.out.print("Enter Symbol: ");
        String symbol = sc.next();

        System.out.print("Enter Rows: ");
        int rows = sc.nextInt();

        System.out.println("Choose Pattern:");
        System.out.println("1. Inverted Pattern");
        System.out.println("2. Full Pyramid");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                invertedPattern(symbol, rows);
                break;

            case 2:
                fullPyramid(symbol, rows);
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}