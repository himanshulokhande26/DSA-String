import java.util.Scanner;

public class Q6_ASCIIValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String str = sc.nextLine();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            System.out.println("The ASCII value of " + ch + " is " + (int) ch);
        }
        sc.close();
    }
}
