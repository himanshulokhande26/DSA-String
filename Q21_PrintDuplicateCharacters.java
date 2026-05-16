// Q21. Print duplicate characters in a string.

import java.util.*;
public class Q21_PrintDuplicateCharacters {
    public static void printDuplicates(String str) {
        HashMap<Character, Integer> counts = new HashMap<>();
        for (char c : str.toCharArray()) counts.put(c, counts.getOrDefault(c, 0) + 1);
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1 && entry.getKey() != ' ') {
                System.out.print(entry.getKey() + " ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        printDuplicates("programming"); // r g m 
    }
}