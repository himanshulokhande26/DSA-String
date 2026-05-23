// Q28. Implement string compression (e.g., "aaabb" -> "a3b2").
class Q28_StringCompression {

    public static String compress(String str) {

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {

            char current = str.charAt(i);
            int count = 1;

            // Count same consecutive characters
            while (i + 1 < str.length() &&
                    str.charAt(i) == str.charAt(i + 1)) {

                count++;
                i++;
            }

            ans.append(current);
            ans.append(count);
        }

        // Return compressed string only if smaller
        if (ans.length() < str.length()) {
            return ans.toString();
        }

        return str;
    }

    public static void main(String[] args) {

        System.out.println(compress("aaabb")); // a3b2
        System.out.println(compress("aabcccccaaa")); // a2b1c5a3
    }
}