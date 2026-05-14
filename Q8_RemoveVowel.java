// Q8 Remove all voewl from the string.

import java.util.*;

public class Q8_RemoveVowel {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String");
        String str = sc.nextLine();
        System.out.println(str.replaceAll("[aeiouAEIOU]", ""));
        sc.close();
    }
}