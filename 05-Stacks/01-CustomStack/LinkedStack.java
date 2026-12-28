import java.util.EmptyStackException;

/** A stack built on linked nodes. The head of the list is the top of the stack. */
public class LinkedStack<T> {

    private static class Node<T> {
        private final T data;
        private final Node<T> next;

        Node(T data, Node<T> next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node<T> top;
    private int size = 0;

    /** Adds an item to the top. Always O(1) */
    public void push(T item) {
        top = new Node<>(item, top);
        size++;
    }

    /** Removes and returns the top item. O(1) */
    public T pop() {
        T data = peek();
        top = top.next;
        size--;
        return data;
    }

    /** Returns the top item without removing it. O(1) */
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
}
