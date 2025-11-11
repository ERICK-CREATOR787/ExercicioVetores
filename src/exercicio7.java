import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {
        // 1. Armazenar 10 nomes em um vetor (array)
        String[] listaAlunos = {
                "Ana Costa",
                "Bruno Silva",
                "Carla Santos",
                "Daniel Oliveira",
                "Eduarda Souza",
                "Fernando Gomes",
                "Gabriela Lima",
                "Hugo Pereira",
                "Isabela Rocha",
                "João Almeida"
        };

        // Imprime a lista para referência
        System.out.println("--- Lista de Alunos (10 Nomes) ---");
        for (int i = 0; i < listaAlunos.length; i++) {
            System.out.println((i + 1) + ". " + listaAlunos[i]);
        }
        System.out.println("----------------------------------");

        // Inicializa o Scanner para receber a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // 2. Pedir um nome para buscar
        System.out.print("Digite o nome do aluno que deseja buscar: ");
        String nomeBusca = scanner.nextLine();


        boolean encontrado = false;


        int posicao = -1;

        // 3. Realizar a busca sequencial

        for (int i = 0; i < listaAlunos.length; i++) {

            if (listaAlunos[i].equalsIgnoreCase(nomeBusca)) {
                encontrado = true;
                posicao = i + 1;
                break;
            }
        }

        // 4. Informar o resultado da busca
        System.out.println("\n--- Resultado da Busca ---");
        if (encontrado) {
            System.out.println("✅ O nome '" + nomeBusca + "' foi encontrado na lista!");
            System.out.println("Posição: " + posicao);
        } else {
            System.out.println("❌ O nome '" + nomeBusca + "' não está na lista de alunos.");
        }


        scanner.close();
    }
}