import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Path path = Path.of("produtos.json");
        ObjectMapper mapper = new ObjectMapper();

        while (true) {

            System.out.println();
            System.out.println("Escolha qual opção deseja realizar no sistema: ");
            System.out.println("1 - Consultar todos os produto");
            System.out.println("2 - Consultar produto por ID");
            System.out.println("3 - Cadastrar produto");
            System.out.println("4 - Excluir produto");
            System.out.println("5 - Editar produto");
            System.out.println("6 - Sair");
            System.out.println();

            int opcao;
            try {
                opcao = sc.nextInt();
            }
            catch (Exception e) {
                throw new Error("Letras não são válidas no menu");
            }

            switch (opcao) {
                case 1:
                    try {
                        System.out.println("Consulta de produtos");

                        String conteudo = Files.readString(path);
                        System.out.println(conteudo);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                case 2:
                    try {
                        sc.nextLine();

                        System.out.print("Digite o id do produto: ");
                        int id = sc.nextInt();

                        ArrayList<Produto> listaAtualizada = new ArrayList<>();

                        if (Files.exists(path) && Files.size(path) > 0) {
                            String conteudoAtual = Files.readString(path);
                            listaAtualizada = mapper.readValue(conteudoAtual,
                                    new TypeReference<ArrayList<Produto>>() {
                                    });
                        }

                        System.out.println(listaAtualizada.get(--id));
                    } catch (Exception e) {
                        System.out.println("Não foi possível encontrar produto com este ID");
                        e.printStackTrace();
                    }
                    break;
                case 3:
                    try {
                        sc.nextLine();

                        System.out.print("Digite o nome do produto: ");
                        String nome = sc.nextLine();

                        System.out.print("Digite a descrição do produto: ");
                        String descricao = sc.nextLine();

                        System.out.print("Digite o preço do produto: ");
                        double preco = sc.nextDouble();

                        System.out.print("Digite a quantidade do produto: ");
                        int quantidade = sc.nextInt();


                        ArrayList<Produto> listaAtualizada = new ArrayList<>();

                        if (Files.exists(path) && Files.size(path) > 0) {
                            String conteudoAtual = Files.readString(path);
                            listaAtualizada = mapper.readValue(conteudoAtual,
                                    new TypeReference<ArrayList<Produto>>() {
                                    });
                        }

                        int id = 1; // o id é settado como 1 por default caso a lista tenha size 0
                        if (listaAtualizada.size() > 0) id = listaAtualizada.size() + 1;

                        Produto novoProduto = new Produto(id, nome, descricao, preco, quantidade);

                        listaAtualizada.add(novoProduto);

                        mapper.writerWithDefaultPrettyPrinter()
                                .writeValue(path.toFile(), listaAtualizada);

                        System.out.println("Produto cadastrado com sucesso");
                    } catch (Exception e) {
                        System.out.println("Erro ao cadastrar o produto: " + e.getMessage());
                        e.printStackTrace();
                    }
                    break;

                case 4:
                    try {
                        sc.nextLine();

                        System.out.print("Digite o id do produto: ");
                        int id = sc.nextInt();

                        ArrayList<Produto> listaAtualizada = new ArrayList<>();

                        if (Files.exists(path) && Files.size(path) > 0) {
                            String conteudoAtual = Files.readString(path);
                            listaAtualizada = mapper.readValue(conteudoAtual,
                                    new TypeReference<ArrayList<Produto>>() {
                                    });
                        }

                        listaAtualizada.remove(--id);

                        mapper.writerWithDefaultPrettyPrinter()
                                .writeValue(path.toFile(), listaAtualizada);
                    } catch (Exception e) {
                        System.out.println("Erro ao excluir o produto: " + e.getMessage());
                        e.printStackTrace();
                    }
                    break;


                case 5:
                    try {
                        sc.nextLine();

                        System.out.print("Digite o id do produto: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Digite o nome do produto: ");
                        String nome = sc.nextLine();

                        System.out.print("Digite a descrição do produto: ");
                        String descricao = sc.nextLine();

                        System.out.print("Digite o preço do produto: ");
                        double preco = sc.nextDouble();

                        System.out.print("Digite a quantidade do produto: ");
                        int quantidade = sc.nextInt();

                        ArrayList<Produto> listaAtualizada = new ArrayList<>();

                        if (Files.exists(path) && Files.size(path) > 0) {
                            String conteudoAtual = Files.readString(path);
                            listaAtualizada = mapper.readValue(conteudoAtual,
                                    new TypeReference<ArrayList<Produto>>() {
                                    });
                        }


                        Produto novoProduto = new Produto(id, nome, descricao, preco, quantidade);

                        boolean encontrado = false;
                        for (int i = 0; i < listaAtualizada.size(); i++) {
                            if (listaAtualizada.get(i).id() == id) {
                                listaAtualizada.set(i, novoProduto);
                                encontrado = true;
                                break;
                            }
                        }

                        if (encontrado) {
                            mapper.writerWithDefaultPrettyPrinter().writeValue(path.toFile(), listaAtualizada);
                            System.out.println("Produto editado com sucesso");
                        } else {
                            System.out.println("Produto com o ID " + id + " não foi encontrado.");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;

                case 6:
                    System.out.println("Fim do programa");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Apenas números entre 1 e 6 são permitidos");
                    System.exit(0);
            }
        }
    }
}
