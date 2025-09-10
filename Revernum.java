import java.util.Scanner;

public class Revernum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("ingrese numero: ");
        int num = sc.nextInt();

        int rev = 0;
        int copia = num;

       /*  System.out.println("temp= " + copia % 10);  */

        while (copia > 0) {
            int digito = copia % 10;
            rev = rev * 10 + digito;
            copia = copia / 10;
        }

        System.out.println("reversa= " + rev);

        sc.close();
    }
}
