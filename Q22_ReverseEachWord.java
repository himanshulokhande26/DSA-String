// Q22. Reverse each word of a string individually.
class Q22_ReverseEachWord {
    public static String reverseWords(String str) {
        String[] words = str.split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(new StringBuilder(word).reverse()).append(" ");
        }
        return result.toString().trim();
    }
    public static void main(String[] args) {
        System.out.println(reverseWords("Hello World")); // olleH dlroW
    }
}