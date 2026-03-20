public class Banco {
    public static void main(String[] args) {

        Conta conta1 = new Conta();
        conta1.nome = "João";
        conta1.numero = 1;
        conta1.saldo = 1000;
        conta1.limite = 500;

        Conta conta2 = new Conta();
        conta2.nome = "Maria";
        conta2.numero = 2;
        conta2.saldo = 500;
        conta2.limite = 200;

        boolean resultado = conta1.transfere(conta2, 300);

        if (resultado) {
            System.out.println("Transferência realizada!");
        } else {
            System.out.println("Falha na transferência!");
        }

        System.out.println("Saldo João: " + conta1.saldo);
        System.out.println("Saldo Maria: " + conta2.saldo);
    }
}