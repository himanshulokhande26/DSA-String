// Q40. Print all subsequences of a string.
class Q40_Subsequences {
    public static void printSubseq(String str, String current) {
        if (str.isEmpty()) {
            System.out.print(current + " ");
            return;
        }
        printSubseq(str.substring(1), current + str.charAt(0));
        printSubseq(str.substring(1), current);
    }
    public static void main(String[] args) {
        printSubseq("abc", "");
        System.out.println();
    }
}
