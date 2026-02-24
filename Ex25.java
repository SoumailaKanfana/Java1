import java.util.Scanner;

public class Ex25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int max = sc.nextInt();

        for (int i = 1; i < 10; i++) {
            int x = sc.nextInt();
            if (x > max) max = x;
        }

        System.out.println(max);
        sc.close();
    }
}