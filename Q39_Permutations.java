// Q39. Find all permutations of a string.
class Q39_Permutations {
    public static void printPermutations(String str, String ans) {
        if (str.isEmpty()) {
            System.out.print(ans + " ");
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            String ros = str.substring(0, i) + str.substring(i + 1);
            printPermutations(ros, ans + ch);
        }
    }
    public static void main(String[] args) {
        printPermutations("ABC", "");
        System.out.println();
    }
}
