import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[4][4];
        int diagPrincipal = 0, diagSecundaria = 0;

        for (int l = 0; l < 4; l++) {
            for (int c = 0; c < 4; c++) {
                m[l][c] = sc.nextInt();
            }
        }

        for (int l = 0; l < 4; l++) {
            for (int c = 0; c < 4; c++) {
                System.out.printf("%3d ", m[l][c]);
                if (l == c) {
                    diagPrincipal += m[l][c];
                }
                if (l + c == 3) {
                    diagSecundaria += m[l][c];
                }
            }
            System.out.println();
        }

        System.out.println("Soma da diagonal principal: " + diagPrincipal);
        System.out.println("Soma da diagonal secundária: " + diagSecundaria);
    }
}
