// Q13 Check if string 2 is the rotation of string 1
// core logic if str2 is rotation of str1 then str1 + str1 will contain str2

import java.util.Scanner;

public class Q13_StringRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first string");
        String str1 = sc.nextLine();
        System.out.println("Enter the second string");
        String str2 = sc.nextLine();

        if (str1.length() != str2.length()) {
            System.out.println("Not Rotation");
            sc.close();
            return;
        }

        String temp = str1 + str1;
        if (temp.contains(str2)) {
            System.out.println("Rotation");
        } else {
            System.out.println("Not rotation");
        }
        sc.close();
    }
}
