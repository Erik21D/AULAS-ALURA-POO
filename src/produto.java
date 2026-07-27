public class produto {
    private String nome;
    private double preço;

    public produto(String nome, double preço) {
        this.nome = nome;
        this.preço = preço;
    }

    public String getNome() {
        return nome;
    }

    public double getPreço() {
        return preço;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreço(double preço) {
        this.preço = preço;
    }

    public void aplicarDesconto(double percentual) {
        double desconto = preço * (percentual / 100);
        preço -= desconto;
    }
}
