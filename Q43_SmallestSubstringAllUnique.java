import java.util.*;

// Q43. Find the smallest substring which contains all unique characters of the string.
class Q43_SmallestSubstringAllUnique {
    public static String findSmallestWindow(String str) {
        Set<Character> uniqueChars = new HashSet<>();
        for (char c : str.toCharArray()) uniqueChars.add(c);
        int distinctCount = uniqueChars.size();

        int[] count = new int[256];
        int left = 0, right = 0, minLen = Integer.MAX_VALUE, minStart = 0, currCount = 0;

        while (right < str.length()) {
            if (count[str.charAt(right)] == 0) currCount++;
            count[str.charAt(right)]++;
            right++;

            while (currCount == distinctCount) {
                if (right - left < minLen) {
                    minLen = right - left;
                    minStart = left;
                }
                count[str.charAt(left)]--;
                if (count[str.charAt(left)] == 0) currCount--;
                left++;
            }
        }
        return str.substring(minStart, minStart + minLen);
    }
    public static void main(String[] args) {
        System.out.println(findSmallestWindow("aabcbcdbca")); // dbca
    }
}
