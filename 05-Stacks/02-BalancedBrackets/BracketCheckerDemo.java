public class BracketCheckerDemo {

    public static void main(String[] args) {
        String[] examples = {
            "(a + b) * [c - d]",
            "{ int[] x = {1, 2}; }",
            "(a + b]",
            "((a + b)",
            "a + b)",
            ""
        };

        for (String example : examples) {
            String result = BracketChecker.isBalanced(example) ? "balanced" : "NOT balanced";
            System.out.println("\"" + example + "\" -> " + result);
        }
    }
}
