import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 0;
        double suma = 0;

        while (contador < 5) {
            System.out.print("nota " + (contador+1) + ": ");
            double n = sc.nextDouble();
            suma = suma + n;
            contador = contador + 1;
        }

        double prom = suma / 5;

        System.out.println("promedio= " + prom);

        if (prom >= 3.0) {
            System.out.println("aprueba");
        } else {
            System.out.println("reprueba");
        }

        sc.close();
    }
}
