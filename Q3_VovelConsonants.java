// Q3 Count vowels and consonants in the string

public class Q3_VovelConsonants {
    public static void main(String[] args) {
        String str = "HiMaNsHU";
        str = str.toLowerCase();
        int count_v = 0;
        int count_c = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
                    || str.charAt(i) == 'u') {
                count_v++;
            } else {
                count_c++;
            }
        }
        System.out.println("Number of vowels in the string are " + count_v + " and number of consonants are " + count_c);
    }
}
