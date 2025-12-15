/*
 * Dadas una base y un exponente enteros, calcular la potencia.
 */
import java.util.Scanner;

public class Ejercicio20 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int exp = 0;
        double base, resultado;

        System.out.println("Introduce la base de la potencia ");
        base = sc.nextDouble();

        System.out.println("Introduce el exponente de la potencia ");
        exp = sc.nextInt();

        resultado = 1;

        if (exp < 0) {
            base = 1 / base;
            exp = Math.abs(exp);
        }
        for (int i = 1; i <= exp; i++) {
            resultado = (resultado * base);
        }
        System.out.println("El resultado de la potencia es :  " + resultado);
        System.out.println("Según Math.pow: " + Math.pow(base, exp));
    }
    
}
