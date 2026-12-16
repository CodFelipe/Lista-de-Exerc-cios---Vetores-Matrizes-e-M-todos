import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] notas = new int[3][2];
        int totalGeral = 0;

        for (int l = 0; l < 3; l++) {
            for (int c = 0; c < 2; c++) {
                notas[l][c] = sc.nextInt();
            }
        }

        for (int l = 0; l < 3; l++) {
            int somaAluno = 0;
            for (int c = 0; c < 2; c++) {
                somaAluno += notas[l][c];
            }
            totalGeral += somaAluno;
            System.out.println("Soma do aluno " + (l + 1) + ": " + somaAluno);
        }

        System.out.println("Total geral: " + totalGeral);
    }
}
