import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] salarios = new double[5];

        for (int i = 0; i < 5; i++) {
            salarios[i] = sc.nextDouble();
            if (salarios[i] < 2000.00) {
                salarios[i] = salarios[i] * 1.10;
            }
        }

        for (int i = 0; i < 5; i++) {
            System.out.printf("Funcionário %d: R$ %.2f\n", (i + 1), salarios[i]);
        }
    }
}
