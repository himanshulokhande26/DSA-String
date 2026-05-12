// Q2 Check the given string is plaindrome or not ?


import java.util.*;

public class Q2_PlaindromeString {
    public static void main(String[] args) {
        String str = "Naman";

        str = str.toLowerCase();
        int start = 0;
        int end = str.length() - 1;
        boolean is_plaindrom = true;
        while (start < end) {
            if (str.charAt(start) != str.charAt(end)) {
                is_plaindrom = false;
                break;
            }
            start++;
            end--;
        }

        if (is_plaindrom) {
            System.out.println("The given string is plaindrom");
        } else {
            System.out.println("The given string is not plaindrom");
        }
    }
}