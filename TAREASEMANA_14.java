/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana_14;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class TAREASEMANA_14 {

    // función
    public static double promedio(double n1, double n2, double n3){
        double p = (n1 + n2 + n3) / 3;
        return p;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double n1, n2, n3;

        System.out.println("Ingrese nota 1:");
        n1 = sc.nextDouble();

        System.out.println("Ingrese nota 2:");
        n2 = sc.nextDouble();

        System.out.println("Ingrese nota 3:");
        n3 = sc.nextDouble();

        double resultado = promedio(n1, n2, n3);

        System.out.println("El promedio es: " + resultado);
    }
    
}
