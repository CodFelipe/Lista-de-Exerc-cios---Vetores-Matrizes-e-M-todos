import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[4][3];
        int maior = 0, menor = 0;

        for (int l = 0; l < 4; l++) {
            for (int c = 0; c < 3; c++) {
                m[l][c] = sc.nextInt();
                if (l == 0 && c == 0) {
                    maior = m[l][c];
                    menor = m[l][c];
                } else {
                    if (m[l][c] > maior) maior = m[l][c];
                    if (m[l][c] < menor) menor = m[l][c];
                }
            }
        }

        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
    }
}
