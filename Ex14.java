import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        int inv = 0;

        while (n != 0) {
            inv = inv * 10 + n % 10;
            n /= 10;
        }

        System.out.println(temp == inv);
        sc.close();
    }
}