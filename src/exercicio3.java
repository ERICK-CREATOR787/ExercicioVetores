import java.util.Scanner;

public class exercicio3 {
    // 3. Ler 5 notas (double) e exibir a média
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[5];
        double soma = 0;
        System.out.println("\n--- Exercício 3 ---");
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite a " + (i + 1) + "ª nota: ");
            notas[i] = sc.nextDouble();
            soma += notas[i];
        }
        System.out.println("Média das notas = " + (soma / 5));
    }
}
