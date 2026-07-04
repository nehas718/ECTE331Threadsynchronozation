package projectthread2;
/**

 * Runs {@link ThreadA} and {@link ThreadB} concurrently, coordinated by
 * a fresh {@link SyncGates} instance each time, for a large number of
 * iterations. After each run, the six shared variables are compared
 * against the values hand-calculated in part (a) of the assignment.
 * Because the threads are given a brand-new {@link SharedData} and
 * {@link SyncGates} on every iteration and are started concurrently,
 * repeated runs exercise many different OS thread-scheduling
 * interleavings, which is what makes the verification meaningful: a
 * single passing run would not prove the synchronisation is correct
 * under all scheduling orders, but 1000 consecutive passes gives much
 * stronger confidence.
 *

 */
public class ThreadSyncDemo {

    /** Number of times ThreadA/ThreadB are run back-to-back for verification. */
    private static final int RUNS = 1000;

    /** Expected final value of A1 */
    private static final long EXPECTED_A1 = 125250L;

    /** Expected final value of B1. */
    private static final long EXPECTED_B1 = 31375L;

    /** Expected final value of B2. */
    private static final long EXPECTED_B2 = 145350L;

    /** Expected final value of A2. */
    private static final long EXPECTED_A2 = 190500L;

    /** Expected final value of B3. */
    private static final long EXPECTED_B3 = 270700L;

    /** Expected final value of A3. */
    private static final long EXPECTED_A3 = 350900L;

    /**
     * Runs the verification loop described in part (d) of the
     * assignment: executes ThreadA and ThreadB together {@link #RUNS}
     * times, checking correctness after every run, then prints a
     * summary of how many runs passed.
     *
     * @param args not used
     * @throws InterruptedException if the main thread is interrupted
     *                               while waiting on {@code join()}
     */
    public static void main(String[] args) throws InterruptedException {

        System.out.println("Thread Synchronisation");
        System.out.println("Running " + RUNS + " iterations to verify correctness under any scheduling order.\n");

        int mismatches = 0;

        for (int run = 1; run <= RUNS; run++) {

            // fresh state + fresh semaphores every run, otherwise old
            // permits could carry over and hide a bug
            SharedData data = new SharedData();
            SyncGates gates = new SyncGates();

            ThreadA a = new ThreadA(data, gates, run);
            ThreadB b = new ThreadB(data, gates, run);

            a.start();
            b.start();

            a.join();
            b.join();

            boolean correct =
                    data.A1 == EXPECTED_A1 &&
                    data.B1 == EXPECTED_B1 &&
                    data.B2 == EXPECTED_B2 &&
                    data.A2 == EXPECTED_A2 &&
                    data.B3 == EXPECTED_B3 &&
                    data.A3 == EXPECTED_A3;

            if (!correct) {
                mismatches++;
                System.out.println("Run " + run + " ** MISMATCH ** A1=" + data.A1 + " B1=" + data.B1
                        + " B2=" + data.B2 + " A2=" + data.A2 + " B3=" + data.B3 + " A3=" + data.A3);
            }

            // only print full detail for the first couple of runs and the last one,
            // otherwise 1000 runs of output is unreadable
            if (run <= 2 || run == RUNS) {
                System.out.println("Run " + run + " summary: A1=" + data.A1 + " B1=" + data.B1
                        + " B2=" + data.B2 + " A2=" + data.A2 + " B3=" + data.B3 + " A3=" + data.A3
                        + "  [" + (correct ? "PASS" : "FAIL") + "]\n");
            }
        }

        System.out.println("finished !!");
        System.out.println((RUNS - mismatches) + " / " + RUNS + " runs matched the expected values.");

        if (mismatches == 0) {
            System.out.println("VALID: synchronisation is correct, no race conditions detected.");
        } else {
            System.out.println("WARNING: " + mismatches + " run(s) produced incorrect results - check the sync logic.");
        }

        System.out.println("\nExpected values -> A1=" + EXPECTED_A1 + " B1=" + EXPECTED_B1
                + " B2=" + EXPECTED_B2 + " A2=" + EXPECTED_A2 + " B3=" + EXPECTED_B3 + " A3=" + EXPECTED_A3);
    }
}