import java.util.ArrayDeque;
import java.util.Deque;

/** Back and forward buttons made with two stacks. Every operation moves at most one page. */
public class BrowserHistory {

    private final Deque<Page> backStack = new ArrayDeque<>();
    private final Deque<Page> forwardStack = new ArrayDeque<>();
    private Page current;

    public BrowserHistory(Page homePage) {
        current = homePage;
    }

    /** Opens a new page. The forward history is cleared, like in a real browser. */
    public void visit(Page page) {
        backStack.push(current);
        current = page;
        forwardStack.clear();
    }

    /** Goes back one page. Returns false if there is no earlier page. */
    public boolean back() {
        if (backStack.isEmpty()) {
            return false;
        }
        forwardStack.push(current);
        current = backStack.pop();
        return true;
    }

    /** Goes forward one page. Returns false if there is no later page. */
    public boolean forward() {
        if (forwardStack.isEmpty()) {
            return false;
        }
        backStack.push(current);
        current = forwardStack.pop();
        return true;
    }

    public Page getCurrent() {
        return current;
    }
}
