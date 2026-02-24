import java.util.Scanner;

public class Ex55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        System.out.println(age >= 18 ? "Accès autorisé" : "Accès refusé");
        sc.close();
    }
}