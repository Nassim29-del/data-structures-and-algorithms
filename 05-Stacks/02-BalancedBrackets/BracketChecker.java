import java.util.ArrayDeque;
import java.util.Deque;

/** Uses a stack to check that (), [] and {} are closed in the right order. */
public class BracketChecker {

    /** Time: O(n), Space: O(n) */
    public static boolean isBalanced(String text) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : text.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                // A closing bracket must match the most recent open one
                if (stack.isEmpty() || !matches(stack.pop(), c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty(); // anything left was never closed
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')')
                || (open == '[' && close == ']')
                || (open == '{' && close == '}');
    }
}
