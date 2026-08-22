package src.com.adse2509.util;

/**
 * Provides a utility method for displaying visual separators in console output
 * 
 * <p>This class is intended for use where a consistent visual separation between sections
 * of console output is required.
 * <p>
 * 
 * @author Machuki
 */
public final class Spacer
{
    private Spacer () {/* Prevent instantiation */}
    /**
     * Prints a horizontal separator consisting of 80 hyphens (dashes), followed by
     * a blank line to standard output stream.
     */
    // Utility method for visual separation
    public static void separator()
    {
        System.out.println("-".repeat(75));
        System.out.println();
    }
}