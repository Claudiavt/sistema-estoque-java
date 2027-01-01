import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        Estoque estoque = new Estoque();

        int opcao= -1;
        
        while (opcao!=0) {
            System.out.println("===== SISTEMA DE ESTOQUE =====");

            System.out.println("1 - Cadastrar produto"); 

            System.out.println("2 - Listar produtos");

            System.out.println("3 - Buscar produto");

            System.out.println("4 - Remover produto");

            System.out.println("5 - Adicionar unidades ao estoque");
            
            System.out.println("6 - Retirar unidades do estoque");
            
            System.out.println("0 - Sair");
           
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();

            } catch (InputMismatchException e) {
                System.out.println("Opção inválida! Digite um número.");
                scanner.nextLine();
                continue;
            }
            
            switch (opcao) {
                case 1:{
                    // Cadastrar produto
                    scanner.nextLine();
                    try {
                        
                        System.out.println("Nome do produto: ");
                        String nome = scanner.nextLine();

                        System.out.println("Preço do produto: ");
                        double preco = scanner.nextDouble();

                        System.out.println("Quantidade do produto: ");
                        int quantidade = scanner.nextInt();

                        Produto produto = new Produto(nome, preco, quantidade);

                        estoque.adicionarProduto(produto);

                    }catch (InputMismatchException e) {
                        System.out.println("Tipo de dado inválido. Digite um valor numérico.");
                        scanner.nextLine();

                    }catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 2:{
                    // Listar produtos
                    if (estoque.listarProdutos().isEmpty()) {
                        System.out.println("Nenhum produto cadastrado.");
                    }else{
                        for (Produto produto : estoque.listarProdutos()) {

                            exibirProduto(produto);
                        }
                    }
                    break;
                }
                case 3:{
                    // Buscar produto
                    try {
                        System.out.println("Código do produto: ");
                        int codigo = scanner.nextInt();
                        Produto produtoEncontrado = estoque.buscaProduto(codigo);

                        if (produtoEncontrado == null) {
                            System.out.println("===========Produto não encontrado.=============");

                        } else {
                            exibirProduto(produtoEncontrado);
                        }

                    }catch (InputMismatchException e) {
                            System.out.println("Tipo de dado inválido. Digite um valor numérico.");
                            scanner.nextLine();
                    }
                    
                    break;
                }
                case 4:{
                    // Remover produto
                    try {
                        System.out.println("Informe o código do produto a ser excluido: ");
                        int codigo = scanner.nextInt();
                        Produto produtoExcluir = estoque.buscaProduto(codigo);

                        if (produtoExcluir == null) {
                            System.out.println("===========Produto não encontrado.=============");
                        } else {
                            estoque.removerProduto(produtoExcluir);
                            System.out.println("Produto removido com sucesso!");
                        }
                        
                    } catch (InputMismatchException e) {
                            System.out.println("Tipo de dado inválido. Digite um valor numérico.");
                            scanner.nextLine();
                    }
                    
                    break;
                }
                case 5:{
                    // Adicionar unidades ao estoque
                    System.out.println("Código do produto: ");
                    
                        try{
                            int codigo = scanner.nextInt();
                            Produto addProduto = estoque.buscaProduto(codigo);

                            if (addProduto == null) {
                                System.out.println("===========Produto não encontrado.=============");
                            } else {
                                System.out.println("Quantas unidades deseja adicionar ao estoque? ");
                                int addQuantidade = scanner.nextInt();
                                    
                                addProduto.adicionarEstoque(addQuantidade);

                                System.out.println("Estoque atualizado com sucesso!");
                            }
                        }catch (InputMismatchException e) {
                            System.out.println("Tipo de dado inválido. Digite um valor numérico.");
                            scanner.nextLine();

                        }catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    
                    break;
                }
                case 6:{
                    // Retirar unidades do estoque
                    System.out.println("Código do produto: ");
                    
                        try {
                            int codigo = scanner.nextInt();
                            Produto removerProduto = estoque.buscaProduto(codigo);
                            
                            if (removerProduto == null) {
                                System.out.println("===========Produto não encontrado.=============");
                            } else {
                                System.out.println("Quantas unidades deseja retirar do estoque? ");

                                int qtdRemover = scanner.nextInt();

                                removerProduto.removerEstoque(qtdRemover);
                            
                                System.out.println("Estoque atualizado com sucesso!"); 
                            }

                        }catch (InputMismatchException e) {
                            System.out.println("Tipo de dado inválido. Digite um valor numérico.");
                            scanner.nextLine();

                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage()); 
                        }
                        break;
                }
                
                case 0:{
                    // Sair
                    System.out.println("Encerrando o sistema...");

                    break;
                }
                default:
                // Opção inválida
                System.out.println("Opção invalida.");
                break;
            }
        }
        scanner.close();
    }
    public static void exibirProduto(Produto produto) {
        System.out.println("===============Produto==============");
        System.out.println("Código: " + produto.getCodigo());
        System.out.println("Nome: " + produto.getNome());
        System.out.printf("Preço: R$ %.2f%n", produto.getPreco());
        System.out.println("Quantidade: " + produto.getQuantidade());
        System.out.println("=====================================");

    }
}
