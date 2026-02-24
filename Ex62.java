import java.util.Scanner;

public class Ex62 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c;

        do {
            c = sc.nextInt();
            if (c == 1) {
                double t = sc.nextDouble();
                System.out.println(t * 9 / 5 + 32);
            }
        } while (c != 2);
        sc.close();
    }
}