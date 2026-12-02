/*Dado int[] v = {5, 8, 12, 3, 7} (n = 5), lea una posición y
 elimine ese elemento desplazando los demás.
 Muestre el arreglo antes y después (solo los n usados). */

import java.util.Scanner;
 
public class Ejercicio6{
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = {5, 8, 12, 3, 7};
        int n = 5;
        mostrar(v, n);
        System.out.print("Posición a eliminar (0-" + (n - 1) + "): ");
        int pos = sc.nextInt();
        if (pos >= 0 && pos < n) {
            for (int i = pos; i < n - 1; i++) {
                v[i] = v[i + 1];
            }
            n--;
            mostrar(v, n);
        } else {
            System.out.println("Posición no válida");
        }
    }
 
    static void mostrar(int[] v, int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(v[i] + " ");
        }
        System.out.println("(n = " + n + ")");
    }
}