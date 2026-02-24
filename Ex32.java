import java.util.Scanner;

public class Ex32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c = 0;

        while (n % 2 == 0) {
            n /= 2;
            c++;
        }

        System.out.println(c);
        sc.close();
    }
}