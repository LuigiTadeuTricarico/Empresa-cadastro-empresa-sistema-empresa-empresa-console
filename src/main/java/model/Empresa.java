import java.util.Scanner;

public class Empresa {

    String nome;
    String cidade;
     // versão atualizada
    // Método para ler dados
    public void lerDados() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome da empresa: ");
        nome = sc.nextLine();

        System.out.print("Digite a cidade: ");
        cidade = sc.nextLine();
    }

    // Método para mostrar dados
    public void mostrarDados() {
        System.out.println("\n--- Dados da Empresa ---");
        System.out.println("Nome: " + nome);
        System.out.println("Cidade: " + cidade);
    }
}