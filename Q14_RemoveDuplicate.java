// Q14 Remove all the duplicate from string

import java.util.HashSet;
import java.util.Scanner;

public class Q14_RemoveDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first String");
        String str = sc.nextLine();

        HashSet<Character> set = new HashSet<>();
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (set.add(ch)) {
                result = result + ch;
            }

        }

        System.out.println("After removing duplicate " + result);
        sc.close();

    }
}
