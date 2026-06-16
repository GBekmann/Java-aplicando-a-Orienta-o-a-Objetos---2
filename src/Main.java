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
        produtoAleatorio.exibirInformacoesProduto();
        produtoAleatorio.aplicarDesconto(10);

        // Exercício 4 - Aluno
        Aluno alunoAleatorio = new Aluno();
        alunoAleatorio.setNome("Vinícius");
        alunoAleatorio.setNota1(10);
        alunoAleatorio.setNota2(6.5);
        alunoAleatorio.setNota3(2);
        alunoAleatorio.setNota4(5);
        alunoAleatorio.calcularMedia();

        // Exercício 5 - Livro
        Livro livro = new Livro();
        livro.setTitulo("O alquimista");
        livro.setAutor("Paulo Coelho");
        livro.exibirDetalhes();

    }
}