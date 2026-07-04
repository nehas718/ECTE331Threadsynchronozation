package projectthread2;

/**
 * executing FuncA1, FuncA2 and
 * FuncA3 in sequence. FuncA2 depends on FuncB2 (running in
 * {@link ThreadB}) and FuncA3 depends on FuncB3, so this thread blocks
 * on the appropriate {@link SyncGates} semaphore before each of those
 * calls.
 *

 */
public class ThreadA extends Thread {

    /** Shared variables written/read by this thread and ThreadB. */
    private final SharedData data;

    /** Semaphores used to coordinate with ThreadB. */
    private final SyncGates gates;

    /** Identifies which verification run this thread instance belongs to, for logging. */
    private final int run;

    /**
     * Creates a new Thread A for a single verification run.
     *
     * @param data  the shared variable holder for this run
     * @param gates the semaphore set used to synchronise with ThreadB
     * @param run   the run number, used only for log output
     */
    public ThreadA(SharedData data, SyncGates gates, int run) {
        super("ThreadA");
        this.data = data;
        this.gates = gates;
        this.run = run;
    }

    /**
     * Executes FuncA1, FuncA2 and FuncA3 in order, waiting on the
     * relevant semaphore before each call that depends on Thread B's
     * output, and releasing a semaphore after each call that Thread B
     * depends on.
     */
    @Override
    public void run() {
        try {
            funcA1();
            gates.gateA1.release();   // let ThreadB know A1 is ready

            gates.gateB2.acquire();   // wait for B2 before computing A2
            funcA2();
            gates.gateA2.release();   // let ThreadB know A2 is ready

            gates.gateB3.acquire();   // wait for B3 before computing A3
            funcA3();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("ThreadA was interrupted on run " + run);
        }
    }

    /**
     * FuncA1: computes A1 as the sum from 0 to 500. Has no
     * dependencies, so it runs as soon as the thread starts.
     */
    private void funcA1() {
        data.A1 = SumUtil.sumTo(500);
        System.out.println("Run " + run + " | FuncA1 -> A1 = " + data.A1);
    }

    /**
     * FuncA2: computes A2 as B2 plus the sum from 0 to 300. Requires
     * B2 to already have been written by ThreadB.
     */
    private void funcA2() {
        data.A2 = data.B2 + SumUtil.sumTo(300);
        System.out.println("Run " + run + " | FuncA2 -> A2 = " + data.A2 + " (used B2 = " + data.B2 + ")");
    }

    /**
     * FuncA3: computes A3 as B3 plus the sum from 0 to 400. Requires
     * B3 to already have been written by ThreadB.
     */
    private void funcA3() {
        data.A3 = data.B3 + SumUtil.sumTo(400);
        System.out.println("Run " + run + " | FuncA3 -> A3 = " + data.A3 + " (used B3 = " + data.B3 + ")");
    }
}