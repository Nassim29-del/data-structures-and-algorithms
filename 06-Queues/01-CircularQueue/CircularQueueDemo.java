public class CircularQueueDemo {

    public static void main(String[] args) {
        CircularQueue<String> queue = new CircularQueue<>(3);
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        System.out.println("Added A, B, C. Full? " + queue.isFull());
        System.out.println("Add D while full: " + queue.enqueue("D"));

        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Add D again: " + queue.enqueue("D")); // wraps around to index 0

        System.out.print("Remaining: ");
        while (!queue.isEmpty()) {
            System.out.print(queue.dequeue() + " ");
        }
        System.out.println();
    }
}
