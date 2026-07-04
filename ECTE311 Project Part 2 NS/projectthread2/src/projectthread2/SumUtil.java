package projectthread2;

/**
 * Utility class for the summation term (sum from i=0 to n of i) used by

 */
public class SumUtil {

    /**
     * Private constructor to prevent instantiation, since this class
     * only exposes static utility methods.
     */
    private SumUtil() {
        // no instances needed, only static access
    }

    /**
     * Computes the sum of all integers from 0 to n inclusive, using a
     * loop (as required by the assignment, rather than the closed-form
     * formula n*(n+1)/2 given in the PDF footnote).
     *
     * @param n the upper bound of the summation (inclusive), must be >= 0
     * @return the sum 0 + 1 + 2 + ... + n
     */
    public static long sumTo(int n) {
        long total = 0;
        for (int i = 0; i <= n; i++) {
            total += i;
        }
        return total;
    }
}