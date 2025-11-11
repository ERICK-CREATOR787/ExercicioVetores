import java.util.Scanner;
public class exercicio1 {
        // 1. Ler 5 números inteiros e exibir todos
        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                int[] numeros = new int[5];

                System.out.println("\n--- Exercício 1 ---");
                for (int i = 0; i < 5; i++) {
                    System.out.print("Digite o " + (i + 1) + "º número: ");
                    numeros[i] = sc.nextInt();
                }
                System.out.println("Números digitados:");
                for (int n : numeros) {
                    System.out.print(n + " ");
                }
                System.out.println();
        }
    }