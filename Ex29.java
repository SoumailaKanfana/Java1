import java.util.Scanner;

public class Ex29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        if (age < 12) System.out.println("Enfant");
        else if (age < 18) System.out.println("Adolescent");
        else if (age < 60) System.out.println("Adulte");
        else System.out.println("Senior");
        sc.close();
    }
}