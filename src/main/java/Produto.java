public record Produto(int id, String nome, String descricao, double preco, int quantidade) {}

// record contendo todos os atributos que estarão dentro do json
// os atributos nunca mudam, entao é utilizado um record