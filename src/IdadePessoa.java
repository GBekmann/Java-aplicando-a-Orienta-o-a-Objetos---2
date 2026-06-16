public class IdadePessoa {
    private String nome;
    private int idade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void verificarIdade() {
        System.out.println("\n    EXERCÍCIO 2 - IDADEPESSOA");
        if (this.idade < 18) {
            System.out.printf("""
                    =================================
                    O %s é MENOR de idade
                    =================================\n
                    """, this.getNome());
        } else if (this.idade >= 18) {
            System.out.printf("""
                    =================================
                    O %s é MAIOR de idade
                    =================================\n
                    """, this.getNome());
        }
    }
}


