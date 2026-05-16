// Q26. Check if a string can be rearranged to form a palindrome.
class Q26_CanFormPalindrome {
    public static boolean canFormPalindrome(String str) {
        int[] count = new int[256];
        for (char c : str.toCharArray()) count[c]++;
        int oddCount = 0;
        for (int i : count) {
            if (i % 2 != 0) oddCount++;
        }
        return oddCount <= 1;
    }
    public static void main(String[] args) {
        System.out.println(canFormPalindrome("civic")); // true
    }
}