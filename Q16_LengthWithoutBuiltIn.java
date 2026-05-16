// Q16. Find the length of a string without using built-in functions.
class Q16_LengthWithoutBuiltIn {
    public static int getLength(String str) {
        int length = 0;
        try {
            while (true) {
                str.charAt(length);
                length++;
            }
        } catch (IndexOutOfBoundsException e) {
            return length;
        }
    }
    public static void main(String[] args) {
        System.out.println(getLength("hello world")); // 11
    }
}