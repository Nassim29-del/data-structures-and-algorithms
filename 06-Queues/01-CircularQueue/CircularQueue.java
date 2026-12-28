import java.util.NoSuchElementException;

/** A fixed-size queue on an array. The indexes wrap around, so nothing is ever shifted. */
public class CircularQueue<T> {

    private final Object[] items;
    private int front = 0;
    private int size = 0;

    public CircularQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        items = new Object[capacity];
    }

    /** Adds an item at the rear. Returns false if the queue is full. O(1) */
    public boolean enqueue(T item) {
        if (isFull()) {
            return false;
        }
        int rear = (front + size) % items.length;
        items[rear] = item;
        size++;
        return true;
    }

    /** Removes and returns the front item. O(1) */
    public T dequeue() {
        T item = peek();
        items[front] = null;
        front = (front + 1) % items.length;
        size--;
        return item;
    }

    /** Returns the front item without removing it. O(1) */
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return (T) items[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == items.length;
    }

    public int size() {
        return size;
    }
}
