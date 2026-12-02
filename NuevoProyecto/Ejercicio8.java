
import java.util.Scanner;
 
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] tareas = new String[5];
        int n = 0, op;
        do {
            System.out.print("1) Agregar 2) Eliminar 3) Listar 0) Salir: ");
            op = sc.nextInt();
            sc.nextLine();
            if (op == 1) {
                if (n < tareas.length) {
                    System.out.print("Tarea: ");
                    tareas[n] = sc.nextLine();
                    n++;
                } else {
                    System.out.println("Lista llena");
                }
            } else if (op == 2) {
                System.out.print("Número de tarea: ");
                int k = sc.nextInt() - 1;
                if (k >= 0 && k < n) {
                    for (int i = k; i < n - 1; i++) {
                        tareas[i] = tareas[i + 1];
                    }
                    n--;
                }
            } else if (op == 3) {
                for (int i = 0; i < n; i++) {
                    System.out.println((i + 1) + ". " + tareas[i]);
                }
            }
        } while (op != 0);
    }
}
