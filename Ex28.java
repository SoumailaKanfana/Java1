import java.util.Scanner;

public class Ex28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        if ((a % 4 == 0 && a % 100 != 0) || a % 400 == 0) 
        System.out.println("Année biissextile");
        else
        System.out.println("Année non bissextile");
        sc.close();
    }
}