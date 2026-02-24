import java.util.Scanner;

public class Ex64 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int c;

        do {
            c = sc.nextInt();
            switch (c) {
                case 1 -> System.out.println(x * x);
                case 2 -> System.out.println(Math.sqrt(x));
                case 3 -> x = sc.nextInt();
            }
        } while (c != 4);
        sc.close();
    }
}