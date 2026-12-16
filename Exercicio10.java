import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] vendas = new int[3][4];
        int totalGeral = 0, maiorVenda = 0;

        for (int l = 0; l < 3; l++) {
            for (int c = 0; c < 4; c++) {
                vendas[l][c] = sc.nextInt();
                if (vendas[l][c] > maiorVenda) {
                    maiorVenda = vendas[l][c];
                }
            }
        }

        for (int l = 0; l < 3; l++) {
            int somaFunc = 0;
            for (int c = 0; c < 4; c++) {
                somaFunc += vendas[l][c];
            }
            totalGeral += somaFunc;
            System.out.println("Funcionário " + (l + 1) + ": " + somaFunc);
        }

        System.out.println("Total geral: " + totalGeral);
        System.out.println("Maior venda: " + maiorVenda);
    }
}
