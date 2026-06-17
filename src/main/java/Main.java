import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CRUD crud = new CRUD();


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
