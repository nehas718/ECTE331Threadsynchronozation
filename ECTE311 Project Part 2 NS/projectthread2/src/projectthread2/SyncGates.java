package projectthread2;

import java.util.concurrent.Semaphore;

/**
 * Holds the four synchronization semaphores that enforce the
 * FuncA1 -&gt; FuncB2 -&gt; FuncA2 -&gt; FuncB3 -&gt; FuncA3.

 * Each semaphore is created with 0 permits, so it behaves as a
 * one-shot signal: the producing thread calls {@code release()} once
 * its result is ready, and the consuming thread calls {@code acquire()}
 * to block (without busy-waiting or sleeping) until that signal
 * arrives. A fresh {@code SyncGates} instance must be created for
 * every run so that permits from a previous run cannot leak into the
 * next one.
 *

 */
public class SyncGates {

    /** Signalled after FuncA1 completes; awaited before FuncB2 starts. */
    public final Semaphore gateA1 = new Semaphore(0);

    /** Signalled after FuncB2 completes; awaited before FuncA2 starts. */
    public final Semaphore gateB2 = new Semaphore(0);

    /** Signalled after FuncA2 completes; awaited before FuncB3 starts. */
    public final Semaphore gateA2 = new Semaphore(0);

    /** Signalled after FuncB3 completes; awaited before FuncA3 starts. */
    public final Semaphore gateB3 = new Semaphore(0);
}