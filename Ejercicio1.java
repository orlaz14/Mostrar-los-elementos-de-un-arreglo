import java.util.Scanner;

public class Ejercicios1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.println("Elementos del arreglo:");

        for (int i = 0; i < 5; i++) {
            System.out.println((i + 1) + "   " + numeros[i]);
        }

        sc.close();
    }
}