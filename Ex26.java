import java.util.Scanner;

public class Ex26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int min = sc.nextInt();

        for (int i = 1; i < 10; i++) {
            int x = sc.nextInt();
            if (x < min) min = x;
        }

        System.out.println(min);
        sc.close();
    }
}