import java.util.Scanner;

public class exercicio4 {
    // 4. Ler 10 números e mostrar o maior e o menor
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        System.out.println("\n--- Exercício 4 ---");
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
        }
        int maior = numeros[0], menor = numeros[0];
        for (int n : numeros) {
            if (n > maior) maior = n;
            if (n < menor) menor = n;
        }
        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);
    }
}
