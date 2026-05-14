// Q5 Convert Uppercase to lowercase and lowercase to uppercase.

import java.util.*;

public class Q5_UpperLowerCase {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String str = sc.nextLine();
        String lower = "";
        String upper = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // To LowerCase
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
                lower += ch;
            } else {
                lower += ch;
            }

            // To UpperCase
            if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32);
                upper += ch;
            } else {
                upper += ch;
            }
        }

        System.out.println("Original String:" + str);
        System.out.println("Upper Case:" + upper);
        System.out.println("Lower Case:" + lower);
        sc.close();

    }
}