/*Lea la temperatura de los 7 días de la semana en un arreglo.
 Muestre el promedio y los días (por nombre) que superaron
  el promedio. */

import java.util.Scanner;
 
public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] dias = {"Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"};
        double[] t = new double[7];
        double suma = 0;
        for (int i = 0; i < t.length; i++) {
            System.out.print(dias[i] + ": ");
            t[i] = sc.nextDouble();
            suma += t[i];
        }
        double prom = suma / t.length;
        System.out.println("Promedio: " + Math.round(prom * 10) / 10.0);
        System.out.print("Sobre el promedio:");
        for (int i = 0; i < t.length; i++) {
            if (t[i] > prom) {
                System.out.print(" " + dias[i]);
            }
        }
        System.out.println();
    }
}