import java.util.Scanner;

public class Ex59 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = 0;

        for (int i = 0; i < 5; i++) {
            s += sc.nextInt();
        }

        System.out.println(s / 5.0 >= 10 ? "Admis" : "Ajourné");
        sc.close();
    }
}