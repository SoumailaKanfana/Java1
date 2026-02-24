import java.util.Scanner;

public class Ex51 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix = sc.nextInt();

        switch (choix) {
            case 1 -> System.out.println("Bonjour");
            case 2 -> System.out.println("Bonsoir");
            case 3 -> System.out.println("Quitter");
        }
        sc.close();
    }
}