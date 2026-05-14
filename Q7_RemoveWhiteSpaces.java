// Q7 Remove all the whitespace in the string

import java.util.*;

public class Q7_RemoveWhiteSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String");
        String str = sc.nextLine();
        System.out.println(str.trim().replaceAll("\\s",""));
        sc.close();
    }    
}
