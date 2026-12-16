import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] dias = {"Domingo", "Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado"};
        double[] temp = new double[7];
        double soma = 0;
        int posMaisQuente = 0;

        for (int i = 0; i < 7; i++) {
            temp[i] = sc.nextDouble();
            soma += temp[i];
            if (temp[i] > temp[posMaisQuente]) {
                posMaisQuente = i;
            }
        }

        double media = soma / 7;
        System.out.printf("Média da semana: %.1f°C\n", media);
        System.out.println("Dias acima da média:");
        for (int i = 0; i < 7; i++) {
            if (temp[i] > media) {
                System.out.printf("%s (%.1f°C)\n", dias[i], temp[i]);
            }
        }
        System.out.printf("Dia mais quente: %s (%.1f°C)\n", dias[posMaisQuente], temp[posMaisQuente]);
    }
}
