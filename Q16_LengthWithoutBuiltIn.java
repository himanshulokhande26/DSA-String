// Q16. Find the length of a string without using built-in functions.

import java.util.Scanner;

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
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String str = sc.nextLine();
        System.out.println(getLength(str));
        sc.close();
    }
}