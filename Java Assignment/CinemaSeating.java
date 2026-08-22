/**
 * CinemaSeating class representing a simple cinema seating arrangement.
 * @author Machuki
 */

import java.util.Scanner;

public class CinemaSeating {

    // Method to display the current grid
    public static void printSeating(char[][] grid) {
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                System.out.print(grid[r][c]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 5 rows, 6 columns
        char[][] seats = new char[5][6];

        // Fill the initial array with 'O' for available
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 6; c++) {
                seats[r][c] = 'O';
            }
        }

        System.out.println("Current Seating");
        printSeating(seats);

        while (true) {
            System.out.print("\nEnter row (0 to finish): ");
            int row = scanner.nextInt();

            if (row == 0) {
                break; // Stop booking loop
            }

            System.out.print("Enter seat: ");
            int col = scanner.nextInt();

            // Validate array bounds (converting 1-based user input to 0-based array index)
            if (row < 1 || row > 5 || col < 1 || col > 6) {
                System.out.println("Invalid row or seat number. Please try again.");
                continue;
            }

            // Convert to 0-based indexing for Java arrays
            int rowIndex = row - 1;
            int colIndex = col - 1;

            if (seats[rowIndex][colIndex] == 'X') {
                System.out.println("Seat already booked.");
            } else {
                seats[rowIndex][colIndex] = 'X';
                System.out.println("Seat booked.");
            }
        }

        System.out.println("\nFinal Seating");
        printSeating(seats);

        scanner.close();
    }
}