// Q33. Find the longest common substring between two strings.
class Q33_LongestCommonSubstring {
    public static int longestCommonSubstring(String s1, String s2) {
        int m = s1.length(), n = s2.length(), maxLen = 0;
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    maxLen = Math.max(maxLen, dp[i][j]);
                }
            }
        }
        return maxLen;
    }
    public static void main(String[] args) {
        System.out.println(longestCommonSubstring("ABCDGH", "ACDGHR")); // 4 (CDGH)
    }
}
