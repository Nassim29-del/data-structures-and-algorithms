import java.util.ArrayDeque;
import java.util.Queue;

/** Prints jobs in the order they were added (FIFO). */
public class Printer {

    private final Queue<PrintJob> jobs = new ArrayDeque<>();

    /** O(1) */
    public void addJob(PrintJob job) {
        jobs.offer(job);
        System.out.println("Added:    " + job);
    }

    /** Prints the oldest job. Returns false if there is nothing to print. O(1) */
    public boolean printNext() {
        PrintJob job = jobs.poll(); // null when the queue is empty
        if (job == null) {
            return false;
        }
        System.out.println("Printing: " + job);
        return true;
    }

    /** Counts the pages still waiting. O(n) */
    public int pagesWaiting() {
        int total = 0;
        for (PrintJob job : jobs) {
            total += job.getPages();
        }
        return total;
    }
}
