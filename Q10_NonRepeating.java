// Q10 Find the first non repeating character in the array 

import java.util.*;

public class Q10_NonRepeating {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String str = sc.nextLine();
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (map.get(ch) == 1) {
                System.out.println("First non repeating character is: " + ch);
                sc.close();
                return;
            }
        }
        System.out.println("No non repeating character found");
        sc.close();
        
    }
    
}