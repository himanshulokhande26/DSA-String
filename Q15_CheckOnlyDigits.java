// Q15. Check if a string contains only digits.

class Q15_CheckOnlyDigits {
    public static boolean containsOnlyDigits(String str) {
        return str.matches("[0-9]+");
    }
    public static void main(String[] args) {
        System.out.println(containsOnlyDigits("12345")); // true
    }
}