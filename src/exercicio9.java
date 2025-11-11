import java.util.Scanner;

public class exercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        System.out.println("\n--- Exercício 9 ---");
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
        }
        System.out.println("Números positivos:");
        for (int n : numeros) {
            if (n > 0) System.out.print(n + " ");
        }
        System.out.println();
    }
}
