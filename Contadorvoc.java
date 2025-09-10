import java.util.Scanner;

public class Contadorvoc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("escribe una palabra: ");
        String palabra = sc.next();

        int v = 0;
        int c = 0;

        int i = 0;
        /* int x = palabra.length();  */
        while (i < palabra.length()) {
            char letra = palabra.charAt(i);

            if ("aeiouAEIOU".indexOf(letra) != -1) {
                v = v + 1;
            } else {
                c = c + 1;
            }

            i = i + 1;
        }

        System.out.println("vocales: " + v);
        System.out.println("consonantes: " + c);

        sc.close();
    }
}
