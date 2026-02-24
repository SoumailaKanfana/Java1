import java.util.Scanner;

public class Ex60 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = 0;
        int c = 0;

        while (s <= 500) {
            s += sc.nextInt();
            c++;
        }

        System.out.println(c);
        sc.close();
    }
}