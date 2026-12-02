/*Simule 60 lanzamientos de un dado 
con Random y cuente cuántas veces salió cada cara
 usando un arreglo de contadores. Muestre un histograma. */

public class Ejercicio5 {
    public static void main(String[] args) {
        int[] caras = new int[6];
        for (int i = 0; i < 60; i++) {
            int cara = (int) (Math.random() * 6);
            caras[cara]++;
        }
        System.out.println("Histograma de lanzamientos:");
        for (int i = 0; i < caras.length; i++) {
            System.out.print((i + 1) + ": ");
            for (int j = 0; j < caras[i]; j++) {
                System.out.print("*");
            }
            System.out.println(" (" + caras[i] + ")");
        }
    }
    
}
