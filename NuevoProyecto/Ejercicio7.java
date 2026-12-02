import java.util.Arrays;
import java.util.Scanner;
 
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = {3, 9, 14, 20, 0, 0};
        int n = 4;
        System.out.print("Número a insertar: ");
        int x = sc.nextInt();
        int i = n;
        while (i > 0 && v[i - 1] > x) {
            v[i] = v[i - 1];
            i--;
        }
        v[i] = x;
        n++;
        System.out.println("Insertado en la posición " + i);
        System.out.println(Arrays.toString(Arrays.copyOf(v, n)));
    }
}