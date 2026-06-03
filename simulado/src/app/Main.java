package app;

import java.util.Scanner;

import model.Perfil;
import model.Produto;
import model.Usuario;
import service.MovimentacaoService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Usuario admin = new Usuario(1, "Administrador","admin", "123",Perfil.ADMINISTRADOR);

        Usuario operador = new Usuario(2, "Operador","operador", "123",Perfil.OPERADOR);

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

        Produto produto = new Produto(1,"Arroz",100);

        MovimentacaoService movimentacaoService =
                new MovimentacaoService();

        System.out.println("\nUsuário: "
                + usuarioLogado.getNome());

        System.out.println("Perfil: "
                + usuarioLogado.getPerfil());

        System.out.println("\n===== MENU =====");
        System.out.println("1 - Consultar estoque");
        System.out.println("2 - Entrada de produto");
        System.out.println("3 - Saída de produto");
        System.out.println("4 - Excluir produto");

        System.out.print("Escolha: ");
        int opcao = sc.nextInt();

        switch (opcao) {

            case 1:

                System.out.println(
                        "\nProduto: "
                        + produto.getNome());

                System.out.println(
                        "Estoque: "
                        + produto.getEstoque());

                break;

            case 2:

                System.out.print(
                        "Quantidade de entrada: ");

                int entrada = sc.nextInt();

                movimentacaoService.registrarEntrada(
                        produto,
                        entrada,
                        usuarioLogado);

                System.out.println(
                        "Entrada registrada!");

                break;

            case 3:

                System.out.print(
                        "Quantidade de saída: ");

                int saida = sc.nextInt();

                movimentacaoService.registrarSaida(
                        produto,
                        saida,
                        usuarioLogado);

                break;

            case 4:

                if (usuarioLogado.getPerfil()
                        != Perfil.ADMINISTRADOR) {

                    System.out.println(
                            "Acesso negado! Apenas administradores podem excluir produtos.");

                    break;
                }

                System.out.println(
                        "Produto excluído com sucesso!");

                break;

            default:

                System.out.println("Opção inválida.");
        }

        System.out.println("\n===== HISTÓRICO =====");
        movimentacaoService.listarMovimentacoes();

        sc.close();
    }
}