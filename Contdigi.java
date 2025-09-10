import java.util.Scanner;

public class Contdigi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("numero: ");
        long num = sc.nextLong();

        int digitos = 0;
        long copia = num;

        while (copia != 0) {
            
            digitos = digitos + 1;
           /*  long n2 = num * 10; */
            copia = copia / 10;
        }

        System.out.println("tiene " + digitos + " digitos");

       
        sc.close();
    }
}
