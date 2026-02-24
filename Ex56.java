import java.util.Scanner;

public class Ex56 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c = sc.nextInt();

        switch (c) {
            case 1 -> System.out.println("Eau");
            case 2 -> System.out.println("Jus");
            case 3 -> System.out.println("Soda");
        }
        sc.close();
    }
}