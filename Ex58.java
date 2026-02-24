import java.util.Scanner;

public class Ex58 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = 0;
        int n = 1;

        while (s <= 100) {
            s += n;
            System.out.println(n);
            n++;
        }
        sc.close();
    }
}