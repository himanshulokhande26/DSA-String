// Q11 Find the first repeating character in the string.


import java.util.HashSet;
import java.util.Scanner;

public class Q11_FirstRepeating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String str = sc.nextLine();
        HashSet<Character> set = new HashSet<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (set.contains(ch)) {
                System.out.println("The first repeating character is " + ch);
                sc.close();
                return;
            }

            set.add(ch);
        }

        System.out.println("No repeaating character found");
        sc.close();

    }
}
