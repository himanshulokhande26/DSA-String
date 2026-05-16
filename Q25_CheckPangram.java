// Q25. Check whether a string is a pangram (contains all alphabets).

import java.util.HashSet;

class Q25_CheckPangram {
    public static boolean isPangram(String str) {
        HashSet<Character> set = new HashSet<>();
        for (char c : str.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') set.add(c);
        }
        return set.size() == 26;
    }
    public static void main(String[] args) {
        System.out.println(isPangram("The quick brown fox jumps over the lazy dog")); // true
    }
}