public class principalIdadePessoal {
    public static void main(String[] args) {
        IdadePessoa pessoa = new IdadePessoa();
        pessoa.setNome("Erik");
        pessoa.setIdade(21);

        IdadePessoa pessoa2 = new IdadePessoa();
        pessoa2.setNome("Joao");
        pessoa2.setIdade(21);

        System.out.println(pessoa.getNome() + "tem" + pessoa.getIdade() + "anos.");
        pessoa.verificaridade();

        System.out.println(pessoa2.getNome() + "tem" + pessoa2.getIdade() + "anos.");
        pessoa2.verificaridade();
    }
}
