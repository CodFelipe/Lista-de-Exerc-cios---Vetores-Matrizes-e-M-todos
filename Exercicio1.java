import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        int pares = 0, impares = 0, soma = 0;

        for (int i = 0; i < 10; i++) {
            numeros[i] = sc.nextInt();
            soma += numeros[i];
            if (numeros[i] % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        for (int i = 0; i < 10; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println("\nPares: " + pares);
        System.out.println("Ímpares: " + impares);
        System.out.println("Soma: " + soma);
    }
}
