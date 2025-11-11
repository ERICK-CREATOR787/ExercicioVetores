import java.util.Scanner;

public class exercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    // 8. Ler 5 números e gerar um vetor com o dobro
        int[] numeros = new int[5];
        int[] dobro = new int[5];
        System.out.println("\n--- Exercício 8 ---");
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
            dobro[i] = numeros[i] * 2;
        }
        System.out.println("Número | Dobro");
        for (int i = 0; i < 5; i++) {
            System.out.println(numeros[i] + "      | " + dobro[i]);
        }
    }
}
