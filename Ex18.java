import java.util.Scanner;

public class Ex18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean premier = n > 1;

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) premier = false;
        }

        System.out.println(premier);
        sc.close();
    }
}
