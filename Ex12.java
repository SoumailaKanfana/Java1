import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c = 0;

        if (n == 0) c = 1;

        while (n != 0) {
            c++;
            n = n/ 10;
        }

        System.out.println(c);
        sc.close();
    }
}