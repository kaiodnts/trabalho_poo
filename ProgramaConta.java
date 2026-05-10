public class ProgramaConta {
    public static void main(String[] args) {

        Conta conta = new Conta();

        conta.setNumero(4532);
        conta.setTitular("Kaio");

        conta.depositar(800);

        conta.sacar(200);

        System.out.println("Numero da conta: " + conta.getNumero());
        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Saldo: R$ " + conta.getSaldo());
    }
}
