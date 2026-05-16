// Q35. Check if a string is a valid shuffle of two other strings.
class Q35_ValidShuffle {
    public static boolean isValidShuffle(String s1, String s2, String res) {
        if (s1.length() + s2.length() != res.length()) return false;
        int i = 0, j = 0, k = 0;
        while (k < res.length()) {
            if (i < s1.length() && s1.charAt(i) == res.charAt(k)) i++;
            else if (j < s2.length() && s2.charAt(j) == res.charAt(k)) j++;
            else return false;
            k++;
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(isValidShuffle("abc", "def", "dabecf")); // true
    }
}
