import java.util.Scanner;

public class Ex27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = 0;

        for (int i = 0; i < 10; i++) {
            int n = sc.nextInt();
            s=s + n;
        }

        System.out.println(s / 10);
        sc.close();
    }
}