import java.util.Scanner;


// esta classe inteira contem metodos para melhorar a forma como é utilizado o scanner
// caso exista um scanner int, e uma letra for digitada, isto retornara erro
// os metodos dessa classe servem para validar os tipos de dados corretos de cada input no terminal
// caso um scanner int, seja digitado como texto, uma mensagem sera exibida no terminal ao inves do stacktrace

// validar dados do scanner com try catch, cada vez que for utilizar o scanner, geraria duplicidade de codigo
// dessa forma, com os metodos dessa classe, cada vez que precisar de um scanner
// basta apenas utilizar o metodo da classe, dessa forma o codigo fica menor
// e com validação correta para os tipos de dados no terminal

public class Leitura {

    public int lerInt(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);

            // tenta ler o scanner int
            try {
                int valor = sc.nextInt();
                sc.nextLine();
                return valor;
            }

            // caso o dado colocado no terminal seja invalido, ira cair no bloco do catch
            catch (Exception e) {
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
