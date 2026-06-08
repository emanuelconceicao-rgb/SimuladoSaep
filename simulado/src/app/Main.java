package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Perfil;
import model.Produto;
import model.Usuario;
import service.MovimentacaoService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Usuario admin = new Usuario(1, "Administrador","admin", "123", Perfil.ADMINISTRADOR);
        Usuario operador = new Usuario(2, "Operador","operador", "123", Perfil.OPERADOR);

        System.out.println("===== LOGIN =====");

        System.out.print("Usuário: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        Usuario usuarioLogado = null;

        if (login.equals("admin") && senha.equals("123")) {
            usuarioLogado = admin;
        } else if (login.equals("operador") && senha.equals("123")) {
            usuarioLogado = operador;
        }

        if (usuarioLogado == null) {
            System.out.println("Login inválido!");
            sc.close();
            return;
        }

        List<Produto> listaProdutos = new ArrayList<>();
        MovimentacaoService movimentacaoService = new MovimentacaoService();

        System.out.println("\nUsuário: " + usuarioLogado.getNome());
        System.out.println("Perfil: " + usuarioLogado.getPerfil());

        int opcao = 0;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Consultar estoque");
            System.out.println("2 - Entrada de produto (Criar/Cadastrar)");
            System.out.println("3 - Saída de produto");
            System.out.println("4 - Excluir produto");
            System.out.println("5 - Ver Histórico de movimentações");
            System.out.println("0 - Sair da aplicação");

            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    if (listaProdutos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado ainda. Use a opção 2.");
                        break;
                    }
                    System.out.println("\n--- ESTOQUE ATUAL ---");
                    for (Produto p : listaProdutos) {
                        System.out.println("ID: " + p.getId() + " | Produto: " + p.getNome() + " | Estoque: " + p.getEstoque());
                    }
                    break;

                case 2:
                    System.out.println("\n- CADASTRO DE NOVO PRODUTO ---");
                    
                    System.out.print("Digite o ID do produto: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // Limpa o Enter do ID

                    System.out.print("Digite o Nome do produto: ");
                    String nome = sc.nextLine();

                    System.out.print("Digite o Estoque inicial: ");
                    int estoqueInicial = sc.nextInt();
                    sc.nextLine(); // Limpa o Enter do Estoque

                    Produto novoProduto = new Produto(id, nome, 0);
                    listaProdutos.add(novoProduto);

                    movimentacaoService.registrarEntrada(novoProduto, estoqueInicial, usuarioLogado);
                    
                    System.out.println("Produto '" + novoProduto.getNome() + "' criado e guardado na lista!");
                    break;

                case 3:
                    if (listaProdutos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado para dar saída.");
                        break;
                    }
                    
                    System.out.print("Digite o ID do produto para dar saída: ");
                    int idSaida = sc.nextInt();
                    sc.nextLine(); 
                    
                    Produto produtoSelecionadoSaida = null;
                    for (Produto p : listaProdutos) {
                        if (p.getId() == idSaida) {
                            produtoSelecionadoSaida = p;
                            break; 
                        }
                    }
                    
                    if (produtoSelecionadoSaida == null) {
                        System.out.println("Produto com o ID " + idSaida + " não foi encontrado!");
                        break;
                    }

                    System.out.print("Quantidade de saída: ");
                    int templatesaida = sc.nextInt();
                    sc.nextLine(); 

                    
                    boolean sucesso = movimentacaoService.registrarSaida(produtoSelecionadoSaida, templatesaida, usuarioLogado);
                    
                    
                    if (sucesso) {
                        System.out.println("Saída registrada com sucesso para o produto: " + produtoSelecionadoSaida.getNome());
                    }
                    break;
                    
                case 4:
                    if (usuarioLogado.getPerfil() != Perfil.ADMINISTRADOR) {
                        System.out.println("Acesso negado! Apenas administradores podem excluir produtos.");
                        break;
                    }

                    if (listaProdutos.isEmpty()) {
                        System.out.println("Não há produtos para excluir.");
                        break;
                    }

                    System.out.print("Digite o ID do produto que deseja excluir: ");
                    int idExcluir = sc.nextInt();
                    sc.nextLine();
                    
                    Produto produtoParaExcluir = null;
                    for (Produto p : listaProdutos) {
                        if (p.getId() == idExcluir) {
                            produtoParaExcluir = p;
                            break;
                        }
                    }

                    if (produtoParaExcluir != null) {
                        listaProdutos.remove(produtoParaExcluir);
                        System.out.println("Produto '" + produtoParaExcluir.getNome() + "' excluído com sucesso!");
                    } else {
                        System.out.println("Produto não encontrado!");
                    }
                    break;

                case 5:
                    System.out.println("\n=== HISTÓRICO ===");
                    movimentacaoService.listarMovimentacoes();
                    break;

                case 0:
                    System.out.println("Encerrando a aplicação...!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);

        sc.close();
    }
}