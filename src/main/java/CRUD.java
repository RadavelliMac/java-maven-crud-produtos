import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class CRUD {

    Path path = Path.of("produtos.json");
    ObjectMapper mapper = new ObjectMapper();
    Leitura leitura = new Leitura();
    Scanner sc = new Scanner(System.in);

    public void Consultar() {
        try {
            System.out.println("Consulta de produtos");

            String conteudo = Files.readString(path);
            System.out.println(conteudo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void ConsultarPorID() {
        try {

            int id = leitura.lerInt(sc, "Digite o ID: ");

            ArrayList<Produto> listaAtualizada = new ArrayList<>();

            if (Files.exists(path) && Files.size(path) > 0) {
                String conteudoAtual = Files.readString(path);
                listaAtualizada = mapper.readValue(conteudoAtual,
                        new TypeReference<ArrayList<Produto>>() {
                        });
            }

            boolean encontrado = false;
            for (int i = 0; i < listaAtualizada.size(); i++) {
                if (listaAtualizada.get(i).id() == id) {
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                System.out.println(listaAtualizada.get(--id));
            } else {
                System.out.println("Produto com o ID " + id + " não foi encontrado.");
            }

        } catch (Exception e) {
            System.out.println("Não foi possível encontrar produto com este ID");
            e.printStackTrace();
        }
    }

    public void Cadastrar() {
        try {

            String nome = leitura.lerString(sc, "Digite o nome do produto: ");
            String descricao = leitura.lerString(sc, "Digite a descrição do produto: ");
            double preco = leitura.lerDouble(sc, "Digite o preço do produto: ");
            int quantidade = leitura.lerInt(sc, "Digite a quantidade do produto: ");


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
    }

    public void Excluir() {
        try {

            int id = leitura.lerInt(sc, "Digite o ID: ");

            ArrayList<Produto> listaAtualizada = new ArrayList<>();

            if (Files.exists(path) && Files.size(path) > 0) {
                String conteudoAtual = Files.readString(path);
                listaAtualizada = mapper.readValue(conteudoAtual,
                        new TypeReference<ArrayList<Produto>>() {
                        });
            }

            boolean encontrado = false;
            for (int i = 0; i < listaAtualizada.size(); i++) {
                if (listaAtualizada.get(i).id() == id) {
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                listaAtualizada.remove(--id);
            } else {
                System.out.println("Produto com o ID " + id + " não foi encontrado.");
            }


            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(path.toFile(), listaAtualizada);
        } catch (Exception e) {
            System.out.println("Erro ao excluir o produto: " + e.getMessage());
            e.printStackTrace();
        }

    }

    public void Editar() {
        try {

            int id = leitura.lerInt(sc, "Digite o ID: ");
            String nome = leitura.lerString(sc, "Digite o nome do produto: ");
            String descricao = leitura.lerString(sc, "Digite a descrição do produto: ");
            double preco = leitura.lerDouble(sc, "Digite o preço do produto: ");
            int quantidade = leitura.lerInt(sc, "Digite a quantidade do produto: ");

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
    }
}
