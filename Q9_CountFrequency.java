
// Q9 Count the frequency of each character.

import java.util.HashMap;
import java.util.Scanner;

public class Q9_CountFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String str = sc.nextLine().replaceAll("\\s", "");
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        System.out.println(map);
        sc.close();
    }
}
