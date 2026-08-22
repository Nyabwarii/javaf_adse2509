/**
 * This program allows users to input student marks, calculates the corresponding 
 * letter grades, and provides summary statistics including average, highest, 
 * and lowest marks.
 * 
 * @author Machuki
 */

import java.util.Scanner; 

public class StudentGradeCalculator {
    public static void main(String[] args) {
        // Instantiate Scanner object for processing the user input
        Scanner input = new Scanner(System.in);

        // Track the aggregate statistics
        int count = 0;                     
        int sum = 0;                       
        int highest = Integer.MIN_VALUE;   
        int lowest = Integer.MAX_VALUE;    

        // Main execution loop for input processing
        while (true) {
            System.out.print("Enter mark (-1 to finish): ");
            int mark = input.nextInt(); // Read user input integer

            // Terminal condition(Exits loop if user enters -1)
            if (mark == -1) {
                break;
            }

            // Input Validation: ignore out-of-bounds numbers (valid range: 0 to 100)
            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark. Please enter between 0–100.");
                continue; // Skip the rest of the loop and prompt for next input
            }

            // Increment the valid student counter and update the sum
            count++;
            sum += mark;

            // Track the highest and lowest values 
            if (mark > highest) highest = mark;
            if (mark < lowest) lowest = mark;

            // Selection structure for letter grade assignment based on mark range
            if (mark >= 70) {
                System.out.println("Grade: A");
            } else if (mark >= 60) {
                System.out.println("Grade: B");
            } else if (mark >= 50) {
                System.out.println("Grade: C");
            } else if (mark >= 40) {
                System.out.println("Grade: D");
            } else {
                System.out.println("Grade: F"); // Grade for marks below 40
            }
        }

        // Summary report display section
        if (count > 0) {
            // Explicit type casting to double ensures floating-point precision in division
            double average = (double) sum / count;

            System.out.println("Students entered: " + count);
            System.out.println("Average: " + average);
            System.out.println("Highest: " + highest);
            System.out.println("Lowest: " + lowest);
        } else {
            // Safeguard if loop exits before any valid mark was provided
            System.out.println("No valid marks entered.");
        }
    }
}