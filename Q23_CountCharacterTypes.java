// Q23. Count uppercase, lowercase, digits, and special characters in a string.
class Q23_CountCharacterTypes {
    public static void countTypes(String str) {
        int upper = 0, lower = 0, digit = 0, special = 0;
        for (char c : str.toCharArray()) {
            if (Character.isUpperCase(c)) upper++;
            else if (Character.isLowerCase(c)) lower++;
            else if (Character.isDigit(c)) digit++;
            else special++;
        }
        System.out.println("Upper: " + upper + ", Lower: " + lower + ", Digits: " + digit + ", Special: " + special);
    }
    public static void main(String[] args) {
        countTypes("Hello World 123 !@#");
    }
}