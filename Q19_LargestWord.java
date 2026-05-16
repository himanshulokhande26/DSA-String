// Q19. Find the largest word in a string.
class Q19_LargestWord {
    public static String getLargestWord(String str) {
        String[] words = str.split("\\s+");
        String largest = "";
        for (String word : words) {
            if (word.length() > largest.length()) largest = word;
        }
        return largest;
    }
    public static void main(String[] args) {
        System.out.println(getLargestWord("Find the largest word here")); // largest
    }
}