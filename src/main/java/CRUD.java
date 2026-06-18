import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

// esta classe contem todos os metodos do crud, que irao consultar, cadastrar, editar e excluir produto

public class CRUD {

    // instancias

    Path path = Path.of("produtos.json"); // arquivo
    ObjectMapper mapper = new ObjectMapper(); //mapper
    Leitura leitura = new Leitura(); //instancia da classe de inputs
    Scanner sc = new Scanner(System.in); // scanner para inputs

    public void Consultar() {
        try {
            System.out.println("Consulta de produtos");

            // le o arquivo json e carrega em uma variavel
            String conteudo = Files.readString(path);

            // exibie a variavel carregada com os dados do arquivo
            System.out.println(conteudo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void ConsultarPorID() {
        try {

            // pede pro usuario o id do produto especifico
            int id = leitura.lerInt(sc, "Digite o ID: ");

            // cria um array, que posteriormente tera os itens do arquivo json
            ArrayList<Produto> listaAtualizada = new ArrayList<>();

            // se o arquivo existir, e tiver pelo menos 1 registro (size > 0)
            // entao cria uma variavel que carrega os dados do arquivo e coloca esses dados no array
            if (Files.exists(path) && Files.size(path) > 0) {
                String conteudoAtual = Files.readString(path);

                // ↓ transforma objetos json em objetos java
                listaAtualizada = mapper.readValue(conteudoAtual,
                        // typereference diz que a lista deve conter os objetos do record produto
                        new TypeReference<ArrayList<Produto>>() {
                        });
            }

            // para prevenir que o sistema retorne um erro ao digitar um indice do array que nao existe
            // (exemplo: array com 5 itens, e o ID digitado foi 9) é feita essa estrutura abaixo

            // inicia uma variavel boolean como false
            boolean encontrado = false;

            // faz um for na lista com todos os dados do json
            // se o indice estiver presente no array, a variavel vira true
            for (int i = 0; i < listaAtualizada.size(); i++) {

                // ↓ acessa o indice atual (i) na propriedade id
                // e depois compara se o valor é o mesmo com o id digitado pelo usuario
                if (listaAtualizada.get(i).id() == id) {
                    encontrado = true;
                    break;
                }
            }

            // se a variavel for true, entao exibira os produtos correspondente ao ID digitado
            // como em arrays, os indices comecam em 0, enquanto o id comeca em 1,
            // é colocado um decremento antes de exibir os itens
            if (encontrado) {
                System.out.println(listaAtualizada.get(--id));
            } else { // caso o id nao foi encontrado, exibe esta mensagem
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
            // pega o tamanho da lista, e adiciona + 1, sendo assim o proximo id

            Produto novoProduto = new Produto(id, nome, descricao, preco, quantidade);

            listaAtualizada.add(novoProduto);
            // adiciona o novo conteudo na lista

            // adicionar no arquivo json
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
