import java.util.Scanner;

public class Ex15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int max = 0;

        while (n != 0) {
            int c = n % 10;
            if (c > max) max = c;
            n =n / 10;
        }

        System.out.println(max);
        sc.close();
    }
}