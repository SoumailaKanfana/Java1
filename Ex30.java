import java.util.Scanner;

public class Ex30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n >= 16) System.out.println("Très bien");
        else if (n >= 14) System.out.println("Bien");
        else if (n >= 10) System.out.println("Passable");
        else System.out.println("Insuffisant");
        sc.close();
    }
}