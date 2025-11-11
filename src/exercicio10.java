import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor1 = new int[5];
        int[] vetor2 = new int[5];
        int[] combinado = new int[10];

        System.out.println("\n--- Exercício 10 ---");
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + "º número do vetor 1: ");
            vetor1[i] = sc.nextInt();
        }
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + "º número do vetor 2: ");
            vetor2[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            combinado[i] = vetor1[i];
            combinado[i + 5] = vetor2[i];
        }

        System.out.println("Vetor combinado:");
        for (int n : combinado) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
}

