import java.util.Scanner;

public class Ex63 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = 0;
        int c;

        do {
            c = sc.nextInt();
            switch (c) {
                case 1 -> x++;
                case 2 -> x--;
                case 3 -> System.out.println(x);
            }
        } while (c != 4);
        sc.close();
    }
}