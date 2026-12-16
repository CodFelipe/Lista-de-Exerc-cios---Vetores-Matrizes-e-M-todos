import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        int[] b = new int[5];
        int[] c = new int[5];
        int[] d = new int[10];

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < 5; i++) {
            b[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            c[i] = a[i] + b[i];
            d[i * 2] = a[i];
            d[i * 2 + 1] = b[i];
        }

        System.out.print("C: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(c[i] + " ");
        }
        System.out.print("\nD: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(d[i] + " ");
        }
    }
}
