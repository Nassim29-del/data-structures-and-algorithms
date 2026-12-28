import java.util.EmptyStackException;

/** Runs both stack versions to show they behave the same way. */
public class StackDemo {

    public static void main(String[] args) {
        System.out.println("--- ArrayStack ---");
        ArrayStack<Integer> numbers = new ArrayStack<>();
        for (int i = 1; i <= 6; i++) { // more than 4 items, so the array grows
            numbers.push(i * 10);
        }
        System.out.println("Size: " + numbers.size());
        System.out.println("Top: " + numbers.peek());
        System.out.print("Popped: ");
        while (!numbers.isEmpty()) {
            System.out.print(numbers.pop() + " ");
        }
        System.out.println();

        System.out.println("--- LinkedStack ---");
        LinkedStack<String> books = new LinkedStack<>();
        books.push("Math");
        books.push("Physics");
        books.push("Java");
        System.out.println("Size: " + books.size());
        System.out.println("Top: " + books.peek());
        System.out.print("Popped: ");
        while (!books.isEmpty()) {
            System.out.print(books.pop() + " ");
        }
        System.out.println();

        try {
            books.pop();
        } catch (EmptyStackException e) {
            System.out.println("Cannot pop: the stack is empty");
        }
    }
}
