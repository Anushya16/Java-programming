import java.util.Scanner;

public class Example10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;

        while (true) {
            int n = sc.nextInt();

            if (n == -1) {
                break;
            }

            if (n % 2 == 0) {
                sum += n;
            }
        }

        System.out.println(sum);
    }
}