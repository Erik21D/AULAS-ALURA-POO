public class livroPrincipal {
    public static void main(String[] args) {
        livro livro1 = new livro();
        livro1.setTitulo("Castelo Animado");
        livro1.setAutor("Diana Wynne Jones");

        livro livro2 = new livro();
        livro2.setTitulo("O Hobbit");
        livro2.setAutor("J.R.R. Tolkien");

        livro1.exibirDetalhes();
        livro2.exibirDetalhes();
    }
}
