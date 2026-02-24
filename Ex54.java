import java.util.Scanner;

public class Ex54 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();

        switch (m) {
            case 2 -> System.out.println(28);
            case 4, 6, 9, 11 -> System.out.println(30);
            default -> System.out.println(31);
        }
        sc.close();
    }
}