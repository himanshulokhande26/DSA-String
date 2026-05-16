// Q29. Implement run-length encoding for a string. (Similar logic to Q28)
class Q29_RunLengthEncoding {
    public static String encode(String str) {
        StringBuilder dest = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            int runLength = 1;
            while (i + 1 < str.length() && str.charAt(i) == str.charAt(i + 1)) {
                runLength++;
                i++;
            }
            dest.append(str.charAt(i)).append(runLength);
        }
        return dest.toString();
    }
    public static void main(String[] args) {
        System.out.println(encode("wwwwaaadexxxxxx")); // w4a3d1e1x6
    }
}