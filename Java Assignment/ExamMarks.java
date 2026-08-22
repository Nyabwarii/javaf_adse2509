/**
 * ExamMarks - Student Mark Analysis Tool
 * Stores examination marks for 10 students in a 1D array, calculates key 
 * statistics (average, highest, lowest, pass count), and displays both 
 *the initial array and the array sorted in ascending order.
 * 
 * @author Machuki
 */

import java.util.Arrays;

public class ExamMarks {
    public static void main(String[] args) {
        // 1. Store ten integer marks in an array
        int[] marks = {56, 81, 74, 48, 90, 63, 55, 39, 78, 66};

        // 2. Display all the marks
        System.out.print("Marks:\n");
        for (int mark : marks) {
            System.out.print(mark + " ");
        }
        System.out.println();

        // 3. Calculate Average, Highest, Lowest, and 4. Count the passes
        int sum = 0;
        int highest = marks[0];
        int lowest = marks[0];
        int passCount = 0;

        for (int mark : marks) {
            sum += mark;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }

            if (mark >= 50) {
                passCount++;
            }
        }

        double average = (double) sum / marks.length;

        // Output the results
        System.out.println("\nAverage: " + average);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.println("Passed: " + passCount);

        // 5. Sort the array into ascending order and display
        Arrays.sort(marks);

        System.out.println("\nSorted:");
        for (int mark : marks) {
            System.out.print(mark + " ");
        }
        System.out.println();
    }
}