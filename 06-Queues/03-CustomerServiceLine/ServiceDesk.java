import java.util.ArrayDeque;
import java.util.Queue;

/** One desk that serves customers in order and measures how long they wait. */
public class ServiceDesk {

    private final Queue<Customer> line = new ArrayDeque<>();

    public void join(Customer customer) {
        line.offer(customer);
    }

    /** Serves everyone and returns the average wait in minutes. O(n) */
    public double serveAll() {
        int served = 0;
        int clock = 0;
        int totalWait = 0;

        while (!line.isEmpty()) {
            Customer customer = line.poll();
            System.out.println(customer.getName() + " waited " + clock + " min");
            totalWait += clock;
            clock += customer.getServiceMinutes(); // the next person waits for this one
            served++;
        }
        return served == 0 ? 0 : (double) totalWait / served;
    }
}
