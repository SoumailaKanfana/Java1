import java.util.Scanner;

public class Ex61 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = 0;
        int c;

        do {
            c = sc.nextInt();
            switch (c) {
                case 1 -> s += sc.nextInt();
                case 2 -> s = 0;
                case 3 -> System.out.println(s);
            }
        } while (c != 4);
        sc.close();
    }
}