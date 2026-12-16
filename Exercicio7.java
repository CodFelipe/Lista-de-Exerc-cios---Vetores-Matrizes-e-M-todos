import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] original = new int[10];
        int[] temp = new int[10];
        int qtdUnicos = 0;

        for (int i = 0; i < 10; i++) {
            original[i] = sc.nextInt();
            boolean repetido = false;
            for (int j = 0; j < qtdUnicos; j++) {
                if (original[i] == temp[j]) {
                    repetido = true;
                    break;
                }
            }
            if (!repetido) {
                temp[qtdUnicos] = original[i];
                qtdUnicos++;
            }
        }

        int[] semRepetidos = new int[qtdUnicos];
        for (int i = 0; i < qtdUnicos; i++) {
            semRepetidos[i] = temp[i];
        }

        System.out.print("Original: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(original[i] + " ");
        }
        System.out.print("\nSem repetidos: ");
        for (int i = 0; i < semRepetidos.length; i++) {
            System.out.print(semRepetidos[i] + " ");
        }
        System.out.println("\nValores removidos: " + (10 - qtdUnicos));
    }
}
