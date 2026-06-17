import java.util.Scanner;

public class Leitura {

    public int lerInt(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = sc.nextInt();
                sc.nextLine();
                return valor;
            } catch (Exception e) {
                System.out.println("Erro: Entrada inválida. Digite um número inteiro válido.");
                sc.nextLine();
            }
        }
    }

    public double lerDouble(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                double valor = sc.nextDouble();
                sc.nextLine();
                return valor;
            } catch (Exception e) {
                System.out.println("Erro: Entrada inválida. Digite um número decimal (use vírgula ou ponto dependendo do sistema).");
                sc.nextLine();
            }
        }
    }

    public String lerString(Scanner sc, String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine();
    }
}
