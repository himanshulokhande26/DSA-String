// Q41. Generate all valid parentheses combinations for a given n.
class Q41_ValidParentheses {
    public static void generateParenthesis(int n, int open, int close, String s) {
        if (s.length() == n * 2) {
            System.out.print(s + " ");
            return;
        }
        if (open < n) generateParenthesis(n, open + 1, close, s + "(");
        if (close < open) generateParenthesis(n, open, close + 1, s + ")");
    }
    public static void main(String[] args) {
        generateParenthesis(3, 0, 0, "");
        System.out.println();
    }
}
