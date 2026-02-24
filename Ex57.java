import java.util.Scanner;

public class Ex57 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            n = sc.nextInt();
        } while (n % 9 != 0);

        System.out.println(n);
        sc.close();
    }
}