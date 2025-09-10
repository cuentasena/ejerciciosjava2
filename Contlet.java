import java.util.Scanner;

public class Contlet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("frase: ");
        String frase = sc.nextLine();

        System.out.print("letra: ");
        char letra = sc.next().charAt(0);

        int i = 0;
        int cont = 0;

         /* char prueba = frase.charAt(0); 
         System.out.println("la primera letra era= " + prueba); */


        while (i < frase.length()) {
            if (frase.charAt(i) == letra) {
                cont = cont + 1;
            }
            i = i + 1;
        }

        System.out.println("aparece " + cont + " veces");

        sc.close();
    }
}
