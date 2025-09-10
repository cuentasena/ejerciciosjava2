import java.util.Scanner;

public class Calcula {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       /*  double sumaPrueba = n1 + n2 + 10; */
        System.out.print("num1: ");
        double n1 = sc.nextDouble();

        System.out.print("num2: ");
        double n2 = sc.nextDouble();

        System.out.print("operacion (+ - * /): ");
        char op = sc.next().charAt(0);

        double res = 0;

        if (op == '+') {
            res = n1 + n2;
        } else {
            if (op == '-') {
                res = n1 - n2;
            } else {
                if (op == '*') {
                    res = n1 * n2;
                } else {
                    if (op == '/') {
                        res = n1 / n2;
                    }
                }
            }
        }

        System.out.println("resultado: " + res);

        
        sc.close();
    }
}
