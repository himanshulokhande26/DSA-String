// Q4 Count the number of words in the array


// First Approch 
// import java.util.*;

// public class Q4_CountWords {
//     public static void main(String[] args) {
//         String str = "Hi my name is himanshu lokhande and currently working as a software engineer two in google";
//         String[] arr = str.split(" ");
//         System.out.println(arr.length);
//     }
// }


// Second Approch
public class Q4_CountWords {

    public static void main(String[] args) {

        String str = "Java is fun";

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            // check start of a new word
            if (str.charAt(i) != ' ' &&
               (i == 0 || str.charAt(i - 1) == ' ')) {

                count++;
            }
        }

        System.out.println("Number of words are " + count);
    }
}