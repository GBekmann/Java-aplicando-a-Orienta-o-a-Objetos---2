public class Main{
    public static void main(String [] args) {

        //Exercício 1 - ContaBancaria
        ContaBancaria contaAleatoria = new ContaBancaria();

        contaAleatoria.titular = "Eduardo";
        contaAleatoria.setNumeroConta(253462);
        contaAleatoria.setSaldo(2830.50);
        contaAleatoria.imprimirInformacoes();

        //Exercício 2 - IdadePessoa
        IdadePessoa verificadorIdade = new IdadePessoa();
        verificadorIdade.setNome("João");
        verificadorIdade.setIdade(19);
        verificadorIdade.verificarIdade();

        //Exercício 3 - Produto
        Produto produtoAleatorio = new Produto("Celular Motorola", 2500.25);
        System.out.printf("""
                \n
                      EXERCÍCIO 3 - PRODUTO
                ==================================
                Produto: %s
                Preco: R$%.2f
                ==================================
                """, produtoAleatorio.getNome(), produtoAleatorio.getPreco());

        produtoAleatorio.aplicarDesconto(10);
        System.out.printf("""
                       ##  NOVO PREÇO  ##
                ==================================
                Produto: %s
                Preco: R$%.2f
                ==================================\n
                """, produtoAleatorio.getNome(), produtoAleatorio.getPreco());

        // Exercício 4 - Aluno
        Aluno alunoAleatorio = new Aluno();
        alunoAleatorio.setNome("Vinícius");
        alunoAleatorio.setNota1(10);
        alunoAleatorio.setNota2(6.5);
        alunoAleatorio.setNota3(8);
        alunoAleatorio.setNota4(7);
        alunoAleatorio.calcularMedia();

        // Exercício 5 - Livro
        Livro livro = new Livro();
        livro.setTitulo("O alquimista");
        livro.setAutor("Paulo Coelho");
        livro.exibirDetalhes();

    }
}