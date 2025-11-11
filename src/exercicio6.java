import java.util.Scanner;

public class exercicio6 {
    // 6. Ler 8 números e exibir na ordem inversa
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[8];
        System.out.println("\n--- Exercício 6 ---");
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
        }
        System.out.println("Ordem inversa:");
        for (int i = 7; i >= 0; i--) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
    }
}
