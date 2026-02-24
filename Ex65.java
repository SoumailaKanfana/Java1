import java.util.Scanner;

public class Ex65 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c;

        do {
            c = sc.nextInt();
            switch (c) {
                case 1 -> r += sc.nextInt();
                case 2 -> r *= sc.nextInt();
                case 3 -> r %= sc.nextInt();
            }
        } while (c != 4);

        System.out.println(r);
        sc.close();
    }
}