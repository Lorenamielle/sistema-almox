import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;

public class Main {
    private static ArrayList<Produto> estoque = new ArrayList<>();
    //private static Scanner leitor = new Scanner(System.in);
    private static Scanner leitor = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n--- SISTEMA DE ALMOXARIFADO ---");
            System.out.println("1. Adicionar produtos ");
            System.out.println("2. Listar produtos ");
            System.out.println("3. Atualizar produto");
            System.out.println("4. Remover produto");
            System.out.println("5. Pesquisar produto");
            System.out.println("0. Sair");
            System.out.println("Qual serviço deseja usar?");
            opcao = leitor.nextInt();
            leitor.nextLine();

            switch (opcao) {
                case 1:
                    adicionar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    atualizar();
                    break;
                case 4:
                    remover();
                    break;
                case 5:
                    pesquisar();
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } while (opcao != 0);
    }
    public static void adicionar(){
        System.out.println("Código: ");
        double cod = leitor.nextDouble();
        leitor.nextLine();
        System.out.println("Nome: ");
        String nome = leitor.nextLine();
        System.out.println("Quantidade:");
        int quantidade = leitor.nextInt();
        System.out.println("Preço: ");
        double preco = leitor.nextDouble();

        estoque.add(new Produto(cod, nome, quantidade, preco));
        System.out.println("Produto cadastrado! ");
    }
    public static void listar(){
        if (estoque.isEmpty()){
            System.out.println("Estoque vazio.");
        } else {
            for (Produto p: estoque){
                System.out.println(p);
            }
        }
    }
    public static void atualizar(){
        System.out.println("Informe o ID do produto que deseja alterar: ");
        double cod = leitor.nextDouble();
        for (Produto p : estoque){
            if (p.getCod() == cod) {
                System.out.println("Novo nome: ");
                leitor.nextLine();
                p.setNome(leitor.nextLine());
                System.out.println("Nova Quantidade: ");
                p.setQuantidade(leitor.nextInt());
                System.out.println("Produto atualizado!");
                return;
            }
        }
        System.out.println("Código não encontrado.");
    }
    public static void remover(){
        System.out.println("Informe o Código do produto para remover: ");
        double cod = leitor.nextDouble();
        estoque.removeIf(p -> p.getCod() == cod);
        System.out.println("Processo concluído");
    }
    public static void pesquisar(){
        System.out.println("Informe o código que deseja pesquisar:");
        double codEncontrando = leitor.nextDouble();

        boolean encontrado = false;

        for (Produto p: estoque){
            if (Double.valueOf(p.getCod()).equals(codEncontrando)) {
                System.out.println("\nProduto encontrado:");
                System.out.println(p);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Erro: Produto com o código: " + codEncontrando + "não localizado");
        }

    }
}



