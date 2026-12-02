/*Con las ventas de 6 meses {350, 120, 480, 260, 90, 410}
 muestre el total, el mejor mes por nombre y un gráfico 
 de barras con un * por cada 50 dólares. */

public class Ejercicio4 {
       public static void main(String[] args) {
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio"};
        int[] ventas = {350, 120, 480, 260, 90, 410};
        int total = 0, mejor = 0;
        for (int i = 0; i < ventas.length; i++) {
            total += ventas[i];
            if (ventas[i] > ventas[mejor]) {
                mejor = i;
            }
        }
        System.out.println("Total: $" + total);
        System.out.println("Mejor mes: " + meses[mejor] + " ($" + ventas[mejor] + ")");
        for (int i = 0; i < ventas.length; i++) {
            System.out.print(meses[i] + " ");
            for (int k = 0; k < ventas[i] / 50; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

