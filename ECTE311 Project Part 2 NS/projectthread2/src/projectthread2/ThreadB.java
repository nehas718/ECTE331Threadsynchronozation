package projectthread2;

/**
 * executing FuncB1, FuncB2 and
 * FuncB3 in sequence. FuncB2 depends on FuncA1 (running in
 * {@link ThreadA}) and FuncB3 depends on FuncA2, so this thread blocks
 * on the appropriate {@link SyncGates} semaphore before each of those
 * calls.
 *
 */
public class ThreadB extends Thread {

    /** Shared variables written/read by this thread and ThreadA. */
    private final SharedData data;

    /** Semaphores used to coordinate with ThreadA. */
    private final SyncGates gates;

    /** Identifies which verification run this thread instance belongs to, for logging. */
    private final int run;

    /**
     * Creates a new Thread B for a single verification run.
     *
     * @param data  the shared variable holder for this run
     * @param gates the semaphore set used to synchronise with ThreadA
     * @param run   the run number, used only for log output
     */
    public ThreadB(SharedData data, SyncGates gates, int run) {
        super("ThreadB");
        this.data = data;
        this.gates = gates;
        this.run = run;
    }

    /**
     * Executes FuncB1, FuncB2 and FuncB3 in order, waiting on the
     * relevant semaphore before each call that depends on Thread A's
     * output, and releasing a semaphore after each call that Thread A
     * depends on.
     */
    @Override
    public void run() {
        try {
            funcB1();                 // independent, no wait needed

            gates.gateA1.acquire();   // wait for A1 before computing B2
            funcB2();
            gates.gateB2.release();   // let ThreadA know B2 is ready

            gates.gateA2.acquire();   // wait for A2 before computing B3
            funcB3();
            gates.gateB3.release();   // let ThreadA know B3 is ready

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("ThreadB was interrupted on run " + run);
        }
    }

    /**
     * FuncB1: computes B1 as the sum from 0 to 250. Has no
     * dependencies, so it runs as soon as the thread starts.
     */
    private void funcB1() {
        data.B1 = SumUtil.sumTo(250);
        System.out.println("Run " + run + " | FuncB1 -> B1 = " + data.B1);
    }

    /**
     * FuncB2: computes B2 as A1 plus the sum from 0 to 200. Requires
     * A1 to already have been written by ThreadA.
     */
    private void funcB2() {
        data.B2 = data.A1 + SumUtil.sumTo(200);
        System.out.println("Run " + run + " | FuncB2 -> B2 = " + data.B2 + " (used A1 = " + data.A1 + ")");
    }

    /**
     * FuncB3: computes B3 as A2 plus the sum from 0 to 400. Requires
     * A2 to already have been written by ThreadA.
     */
    private void funcB3() {
        data.B3 = data.A2 + SumUtil.sumTo(400);
        System.out.println("Run " + run + " | FuncB3 -> B3 = " + data.B3 + " (used A2 = " + data.A2 + ")");
    }
}