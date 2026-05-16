// Q20. Find the smallest word in a string.
class Q20_SmallestWord {
    public static String getSmallestWord(String str) {
        String[] words = str.split("\\s+");
        String smallest = words[0];
        for (String word : words) {
            if (word.length() < smallest.length()) smallest = word;
        }
        return smallest;
    }
    public static void main(String[] args) {
        System.out.println(getSmallestWord("Find the smallest word here")); // the
    }
}