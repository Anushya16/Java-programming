import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        if (s1.length() != s2.length()) {
            System.out.println("No");
            return;
        }

        int[] count = new int[256];

        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i)]++;
            count[s2.charAt(i)]--;
        }

        boolean anagram = true;

        for (int i = 0; i < 256; i++) {
            if (count[i] != 0) {
                anagram = false;
                break;
            }
        }

        if (anagram)
            System.out.println("Yes");
        else
            System.out.println("No");

        sc.close();
    }
}