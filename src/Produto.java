public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void aplicarDesconto(double percentual){
        double desconto = preco * (percentual / 100);
        preco -= desconto;

        System.out.printf("""
                      PROMOÇÃO IMPERDÍVEL
                ==================================
                Produto: %s
                Preço: R$%.2f
                ==================================
                """,this.getNome(), this.getPreco());
    }

    public void exibirInformacoesProduto(){
        System.out.printf("""
                \n
                      EXERCÍCIO 3 - PRODUTO
                ==================================
                Produto: %s
                Preco: R$%.2f
                ==================================\n
                """, this.getNome(), this.getPreco());

    }

}
