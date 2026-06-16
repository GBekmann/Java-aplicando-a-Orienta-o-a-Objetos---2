public class ContaBancaria {
    private int numeroConta;
    private double saldo;
    String titular;

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void imprimirInformacoes(){
        System.out.printf("""
                    EXERCÍCIO 1 - CONTA BANCÁRIA
                ====================================
                Titular: %s
                N° da conta: %d
                Saldo: R$%.2f
                ====================================\n
                """, titular, this.getNumeroConta(), this.getSaldo());
    }
}
