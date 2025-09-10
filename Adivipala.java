import java.util.Scanner;

public class Adivipala {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //lista pa las palabr
        String p1 = "java";
        String p2 = "python";
        String p3 = "codigo";

        //como en el anterior ejercicio , randomm
        double r = Math.random() * 3; 
        int opcion = (int) r; 

        String secreta = "";
        if (opcion == 0) {
            secreta = p1;
        } else {
            if (opcion == 1) {
                secreta = p2;
            } else {
                secreta = p3;
            }
        }

        String intento = "Nada";
        while (!intento.equals(secreta)) {
            System.out.print("Adivina palabra: ");
            intento = sc.next();

            if (!intento.equals(secreta)) {
                System.out.println("Mal :(");
            }
        }

        System.out.println("Correcto era " + secreta);
        sc.close();
    }
}
