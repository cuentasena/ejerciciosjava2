import java.util.Scanner;

public class Conversortemp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ingrese temp en celsius: ");
        double c = sc.nextDouble();
            /* double prueb = c * 2;  */  

        double f = (c * 9 / 5) + 32;
        double k = c + 273.15;

          /* System.out.println("prue" + prueb); */
        System.out.println("la temp en F es: " + f);
        System.out.println("la temp en K es: " + k);



        sc.close();
    }
}
