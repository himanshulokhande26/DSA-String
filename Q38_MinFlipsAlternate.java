// Q38. Find the minimum number of flips to make a binary string alternate.
class Q38_MinFlipsAlternate {
    public static int minFlips(String s) {
        return Math.min(getFlips(s, '0'), getFlips(s, '1'));
    }
    private static int getFlips(String s, char expected) {
        int flips = 0;
        for (char c : s.toCharArray()) {
            if (c != expected) flips++;
            expected = expected == '0' ? '1' : '0';
        }
        return flips;
    }
    public static void main(String[] args) {
        System.out.println(minFlips("0011")); // 2
    }
}
