package menu;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Lanchonete {
    static ArrayList<Produto> produtos = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static final String PASTA_IMAGENS = "C:" + File.separator + "lanchonete" + File.separator + "imagens" + File.separator;

    public static void main(String[] args) {
        int opcao = -1;
        do {
            menu();
            try {
                opcao = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Por favor, digite um número.");
                sc.nextLine();
                continue;
            }
            switch (opcao) {
                case 1:
                    cadastrarProduto();
                    break;
                case 2:
                    editarProduto();
                    break;
                case 3:
                    excluirProduto();
                    break;
                case 4:
                    listarProduto();
                    break;
                case 5:
                    venderProduto();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção Inválida!");
            }
        } while (opcao != 0);
    }

    static void criarPastaImagens() {
        File pasta = new File(PASTA_IMAGENS);
        if (!pasta.exists()) {
            if (pasta.mkdirs()) {
                System.out.println("Pasta de imagens criada: " + pasta.getAbsolutePath());
            } else {
                System.out.println("Não foi possível criar a pasta de imagens.");
            }
        }
    }

    static void menu() {
        System.out.println("\n ----===== MENU =====----");
        System.out.println("1 - Cadastrar Produto");
        System.out.println("2 - Editar Produto");
        System.out.println("3 - Excluir Produto");
        System.out.println("4 - Listar produto");
        System.out.println("5 - Vender");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    static boolean copiarImagem(String origem, String destino) {
        try {
            Files.copy(new File(origem).toPath(), new File(destino).toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Imagem copiada com sucesso para: " + destino);
            return true;
        } catch (IOException e) {
            System.out.println("Erro ao copiar a imagem: " + e.getMessage());
            return false;
        }
    }

    static void cadastrarProduto() {
        criarPastaImagens(); 

        System.out.print("Qual o código do produto: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        System.out.print("Qual a descrição: ");
        String descricao = sc.nextLine();

        System.out.print("Qual o preço: ");
        double preco = sc.nextDouble();
        sc.nextLine();

        System.out.print("Digite o nome do arquivo da imagem (ex: ovo.jpg): ");
        String nomeArquivo = sc.nextLine();

        String pastaDownloads = System.getProperty("user.home") + File.separator + "Downloads" + File.separator + nomeArquivo;
        String pastaDestino = PASTA_IMAGENS + nomeArquivo;

        if (!copiarImagem(pastaDownloads, pastaDestino)) {
            System.out.println("Falha ao copiar a imagem. Produto não cadastrado.");
            return;
        }

        produtos.add(new Produto(codigo, descricao, preco, nomeArquivo));
        System.out.println("Produto cadastrado com sucesso!");
    }

    static void editarProduto() {
        System.out.print("Digite o código do produto para editar: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        for (Produto p : produtos) {
            if (p.codigo == codigo) {
                System.out.print("Nova descrição: ");
                p.descricao = sc.nextLine();

                System.out.print("Novo preço: ");
                p.preco = sc.nextDouble();
                sc.nextLine();

                System.out.print("Novo caminho da imagem: ");
                String caminhoOriginal = sc.nextLine();
                String nomeArquivo = new File(caminhoOriginal).getName();
                String caminhoDestino = PASTA_IMAGENS + nomeArquivo;

                if (copiarImagem(caminhoOriginal, caminhoDestino)) {
                    p.nomeArquivo = nomeArquivo; 
                }

                System.out.println("Produto atualizado!");
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }

    static void excluirProduto() {
        System.out.print("Digite o código do produto para excluir: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        Iterator<Produto> it = produtos.iterator();
        while (it.hasNext()) {
            Produto p = it.next();
            if (p.codigo == codigo) {
                it.remove();
                System.out.println("Produto removido!");
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }

    static void listarProduto() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }

    static void venderProduto() {
        System.out.print("Digite o código do produto: ");
        int codigo = sc.nextInt();
        System.out.print("Digite a quantidade: ");
        int quantidade = sc.nextInt();
        sc.nextLine();

        for (Produto p : produtos) {
            if (p.codigo == codigo) {
                double total = p.preco * quantidade;
                System.out.println("Total: R$ " + String.format("%.2f", total));
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }
}
