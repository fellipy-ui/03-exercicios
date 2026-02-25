package exercicio01;

public class Conta {
    String correntista;
    int numero;
    double saldo;

    public void deposiar (double valor){
        saldo = saldo + valor;
    }

    public void sacar (double valor){
        saldo = saldo - valor;
    }
}
