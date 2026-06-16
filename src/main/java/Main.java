import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Scanner;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.FileWriter;
import com.fasterxml.jackson.databind.SequenceWriter;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Olá. Escolha qual opção deseja realizar no sistema: ");
        System.out.println("1 - Consultar produto");
        System.out.println("2 - Cadastrar produto");
        System.out.println("3 - Excluir produto");
        System.out.println("4 - Editar produto");
        System.out.println();

        Path path = Path.of("produtos.json");
        ObjectMapper mapper = new ObjectMapper();

        var lista = List.of(new Produto("frango", "sem osso", 15.99, 22));

        int opcao = sc.nextInt();
        switch (opcao) {
            case 1:
                try {
                    System.out.println("Consulta de produtos");

                    String conteudo = Files.readString(path);
                    System.out.println(conteudo);
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 2:
                try {

                    System.out.println("Digite o nome do produto: ");

                    mapper.writerWithDefaultPrettyPrinter()
                            .writeValue(Paths.get("produtos.json").toFile()
                                    ,lista);
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
                break;
        }
        System.out.println();

    }
}

record Produto(String nome, String descricao, double preco, int quantidade) {}