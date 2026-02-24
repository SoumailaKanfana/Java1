import java.util.Scanner;

public class Ex24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = 0, n = 0, z = 0;

        for (int i = 0; i < 10; i++) {
            int x = sc.nextInt();
            if (x > 0) p++;
            else if (x < 0) n++;
            else z++;
        }

        System.out.println(p + "Positifs " + n + "Négatifs " + z + "nuls");
        sc.close();
    }
}