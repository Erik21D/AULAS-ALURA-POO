public class IdadePessoa {
    private String nome;
    private int Idade;

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return Idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        Idade = idade;
    }

    public void verificaridade() {
        if (Idade <= 18) {
            System.out.println("Idade suficiente");
        } else {
            System.out.println("Idade insuficiente");
        }
    }
}
