// Q37. Find the lexicographically smallest and largest substring of length k.
class Q37_SmallestLargestSubstringK {
    public static void getSmallestAndLargest(String s, int k) {
        String smallest = s.substring(0, k);
        String largest = s.substring(0, k);
        for (int i = 1; i <= s.length() - k; i++) {
            String sub = s.substring(i, i + k);
            if (sub.compareTo(smallest) < 0) smallest = sub;
            if (sub.compareTo(largest) > 0) largest = sub;
        }
        System.out.println("Smallest: " + smallest + "\nLargest: " + largest);
    }
    public static void main(String[] args) {
        getSmallestAndLargest("welcometojava", 3);
    }
}
