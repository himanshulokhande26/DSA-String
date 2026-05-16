// Q17. Swap the case of each character (upper -> lower, lower -> upper).
class Q17_SwapCase {
    public static String swapCase(String str) {
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (Character.isUpperCase(c)) sb.append(Character.toLowerCase(c));
            else if (Character.isLowerCase(c)) sb.append(Character.toUpperCase(c));
            else sb.append(c);
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        System.out.println(swapCase("Hello WORLD!")); // hELLO world!
    }
}