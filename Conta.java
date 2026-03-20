// Jvdroid-main: Banco.java

public class Conta {
    public int numero;
    public double saldo;
    public double limite;
    public String nome;

    public boolean saca(double valor) {
        if (saldo + limite >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void deposita(double valor) {
        saldo += valor;
    }

    public boolean transfere(Conta destino, double valor) {
        if (this.saca(valor)) {
            destino.deposita(valor);
            return true;
        }
        return false;
    }
}