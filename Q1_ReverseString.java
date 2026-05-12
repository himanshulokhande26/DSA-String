// Q1 Reverse the String without using the inbuilt function

import java.util.*;

public class Q1_ReverseString {

    public static void main(String[] args) {
        String s = "Hello";
        char[] arr = s.toCharArray();
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

        System.out.println(Arrays.toString(arr));
    }
}