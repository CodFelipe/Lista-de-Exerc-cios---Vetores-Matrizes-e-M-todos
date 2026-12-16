import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] vendas = new int[3][4];

        for (int l = 0; l < 3; l++) {
            for (int c = 0; c < 4; c++) {
                vendas[l][c] = sc.nextInt();
            }
        }

        int maiorDia = 0, valorMaiorDia = 0;

        for (int c = 0; c < 4; c++) {
            int somaDia = 0;
            for (int l = 0; l < 3; l++) {
                somaDia += vendas[l][c];
            }
            System.out.println("Dia " + (c + 1) + ": " + somaDia);
            if (somaDia > valorMaiorDia) {
                valorMaiorDia = somaDia;
                maiorDia = c + 1;
            }
        }

        System.out.println("Maior total: Dia " + maiorDia + " (" + valorMaiorDia + ")");
    }
}
