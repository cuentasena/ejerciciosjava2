import java.util.Scanner;

public class Numpri{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("ingrese numero: ");
        int num = sc.nextInt();

        boolean primo = true;

        /* int div = num % 2;  */

        if (num <= 1) {
            primo = false;
        } else {
            int i = 2;
            while (i < num) {
                if (num % i == 0) {
                    primo = false;
                }
                i = i + 1;
            }
        }

        if (primo == true) {
            System.out.println("es primo");
        } else {
            System.out.println("no es primo");
        }

           
        sc.close();
    }
}
