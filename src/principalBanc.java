public class principalBanc {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();

        conta.setNumeroDeConta(123);
        conta.setSaldo(1000);
        conta.titular = ("Erik");

        System.out.println("Numero de conta" +conta.getNumeroDeConta());
        System.out.println("Saldo atual: " + conta.getSaldo());
        System.out.println("Titular: " + conta.titular);

        conta.setSaldo(1500);
        System.out.println("Novo saldo" + conta.getSaldo());
    }
}
