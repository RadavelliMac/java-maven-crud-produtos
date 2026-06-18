import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // CRUD - Create, Read, Update, Delete

        // instancias necessarias
        Scanner sc = new Scanner(System.in);
        CRUD crud = new CRUD(); // classe aonde executa as funcoes do CRUD


        // while true faz com que o sistema fique rodando infinitamente a menos que o usuario selecione
        // ↓ a opção numero 6, que encerra o bloco de repetição do while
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

            // apenas inicializa a variavel como int, para depois dentro do bloco do try, atribuir
            // o scanner para a variavel, pois caso seja digitado um valor diferente de int, cai no catch
            int opcao;
            try {
                opcao = sc.nextInt();
            }
            catch (Exception e) {
                throw new Error("Letras não são válidas no menu");
            }


            // switch case é uma estrutura de repetição que serve para substituir varios if's e else's
            // fazer o switch na variavel opcao, significa que esta variavel estara sendo analisada
            // quando tiver um numero int que está descrito dentro de um case do switch, o codigo
            // deste mesmo case será executado

            // caso o usuario digite 1 (variavel opcao), cai no case 1
            // switch case precisa de um break ao final, caso contrario ele executa o proximo case independentemente
            switch (opcao) {
                case 1:
                    crud.Consultar();
                    break;

                case 2:
                    crud.ConsultarPorID();
                    break;
                case 3:
                    crud.Cadastrar();
                    break;

                case 4:
                    crud.Excluir();
                    break;

                case 5:
                    crud.Editar();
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
