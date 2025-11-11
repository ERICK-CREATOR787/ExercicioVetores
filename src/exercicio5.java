import java.util.Scanner;

public class exercicio5 {
    // 5. Ler 10 números e contar pares e ímpares
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        int pares = 0, impares = 0;
        System.out.println("\n--- Exercício 5 ---");
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
            if (numeros[i] % 2 == 0) pares++;
            else impares++;
        }
        System.out.println("Pares: " + pares);
        System.out.println("Ímpares: " + impares);
    }
}
