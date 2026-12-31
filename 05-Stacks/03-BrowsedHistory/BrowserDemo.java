/**
 * Demonstrates {@link BrowserHistory} by visiting pages and moving back and forward.
 */
public class BrowserDemo {

    /**
     * Visits a few pages, goes back and forward, and prints the current page
     * after each stage. It ends by showing that a new visit clears the forward
     * history.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory(new Page("Home", "example.com"));
        System.out.println("Start:   " + browser.getCurrent());

        browser.visit(new Page("Courses", "example.com/courses"));
        browser.visit(new Page("Java", "example.com/courses/java"));
        System.out.println("Visited: " + browser.getCurrent());

        browser.back();
        System.out.println("Back:    " + browser.getCurrent());

        browser.forward();
        System.out.println("Forward: " + browser.getCurrent());

        browser.back();
        browser.visit(new Page("Python", "example.com/courses/python"));
        System.out.println("Visited: " + browser.getCurrent());

        if (!browser.forward()) {
            System.out.println("Cannot go forward: a new visit clears the forward stack");
        }
    }
}