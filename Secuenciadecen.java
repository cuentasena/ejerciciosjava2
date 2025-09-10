import java.util.Scanner;

public class Secuenciadecen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("numero positivo: ");
        int n = sc.nextInt();

        int i = n;

        while (i >= 1) {
            System.out.println(i);
            i = i - 1;
        }

        sc.close();
    }
}
