import java.util.Arrays;
import java.util.Scanner;
 
public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[8];
        int[] unicos = new int[8];
        int n = 0;
        for (int i = 0; i < v.length; i++) {
            System.out.print("Valor " + (i + 1) + ": ");
            v[i] = sc.nextInt();
            boolean existe = false;
            for (int k = 0; k < n; k++) {
                if (unicos[k] == v[i]) {
                    existe = true;
                }
            }
            if (!existe) {
                unicos[n] = v[i];
                n++;
            }
        }
        System.out.println("Distintos (" + n + "): " + Arrays.toString(Arrays.copyOf(unicos, n)));
    }
}
