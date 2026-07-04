package projectthread2;

/**
 * Holds the six shared integer variables from Figure 2.1 (A1, A2, A3,
 * B1, B2, B3). A single instance of this class is shared between one
 * {@link ThreadA} and one {@link ThreadB} for the duration of a run.
 * Fields are declared {@code volatile} so that once a value is written
 * by one thread, the other thread is guaranteed to see the latest
 * value when it reads it (on top of the happens-before guarantee
 * already provided by the {@link java.util.concurrent.Semaphore}
 * acquire/release calls in {@link SyncGates}).
 *
 */
public class SharedData {

    /** Result of FuncA1: sum from 0 to 500. */
    public volatile long A1;

    /** Result of FuncA2: B2 + sum from 0 to 300. */
    public volatile long A2;

    /** Result of FuncA3: B3 + sum from 0 to 400. */
    public volatile long A3;

    /** Result of FuncB1: sum from 0 to 250. */
    public volatile long B1;

    /** Result of FuncB2: A1 + sum from 0 to 200. */
    public volatile long B2;

    /** Result of FuncB3: A2 + sum from 0 to 400. */
    public volatile long B3;
}
