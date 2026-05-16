import java.util.*;

// Q44. Find the number of distinct substrings of a string.
class Q44_DistinctSubstrings {
    public static int countDistinctSubstrings(String str) {
        Set<String> set = new HashSet<>();
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j <= str.length(); j++) {
                set.add(str.substring(i, j));
            }
        }
        return set.size();
    }
    public static void main(String[] args) {
        System.out.println(countDistinctSubstrings("ababa")); // 9
    }
}
