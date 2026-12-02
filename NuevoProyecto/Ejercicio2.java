import java.util.Scanner;
 
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número de los estudiantes: ");
        int n = sc.nextInt();
        double[] notas = new double[n];
        int aprobados = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
            if (notas[i] >= 14) {
                aprobados++;
            }
        }
        double pct = aprobados * 100.0 / n;
        System.out.println("Aprobados: " + aprobados + " de " + n);
        System.out.println("Porcentaje: " + Math.round(pct) + "%");
    }
}