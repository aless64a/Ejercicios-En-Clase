import java.util.Arrays;
import java.util.Scanner;
 
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[5];
        for (int i = 0; i < v.length; i++) {
            System.out.print("Valor " + (i + 1) + ": ");
            v[i] = sc.nextInt();
        }
        int[] inv = new int[v.length];
        for (int i = 0; i < v.length; i++) {
            inv[i] = v[v.length - 1 - i];
        }
        System.out.println("Original:  " + Arrays.toString(v));
        System.out.println("Invertido: " + Arrays.toString(inv));
    }
}