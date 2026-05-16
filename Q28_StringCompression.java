// Q28. Implement string compression (e.g., "aaabb" -> "a3b2").
class Q28_StringCompression {
    public static String compress(String str) {
        StringBuilder compressed = new StringBuilder();
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            count++;
            if (i + 1 >= str.length() || str.charAt(i) != str.charAt(i + 1)) {
                compressed.append(str.charAt(i)).append(count);
                count = 0;
            }
        }
        return compressed.length() < str.length() ? compressed.toString() : str;
    }
    public static void main(String[] args) {
        System.out.println(compress("aaabb")); // a3b2
    }
}