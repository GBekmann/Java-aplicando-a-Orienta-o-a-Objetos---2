public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;
    private double nota3;
    private double nota4;
    //É possível fazer com um laço de repetição e uma única variável
    //Porém, os Getters & Setters, não terão um ajuste fino em uma nota específica


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        if(nota1 < 0 && nota1 > 10) {
            System.out.println("""
                    =============================
                            NOTA INVÁLIDA
                           TENTE NOVAMENTE
                    =============================
                    """);
        } else if (nota1 >= 0 && nota1 <= 10){
            this.nota1 = nota1;
        }
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        if(nota2 < 0 && nota2 > 10) {
            System.out.println("""
                    =============================
                            NOTA INVÁLIDA
                           TENTE NOVAMENTE
                    =============================
                    """);
        } else if (nota2 >= 0 && nota2 <= 10){
            this.nota2 = nota2;
        }
    }

    public double getNota3() {
        return nota3;
    }

    public void setNota3(double nota3) {
        if(nota3 < 0 && nota3 > 10) {
            System.out.println("""
                    =============================
                            NOTA INVÁLIDA
                           TENTE NOVAMENTE
                    =============================
                    """);
        } else if (nota3 >= 0 && nota3 <= 10){
            this.nota3 = nota3;
        }

    }

    public double getNota4() {
        return nota4;
    }

    public void setNota4(double nota4) {
        if(nota4 < 0 && nota4 > 10) {
            System.out.println("""
                    =============================
                            NOTA INVÁLIDA
                           TENTE NOVAMENTE
                    =============================
                    """);
        } else if (nota4 >= 0 && nota4 <= 10){
            this.nota4 = nota4;
        }

    }

    public void calcularMedia(){
        double notaFinal = (nota1 + nota2 + nota3 + nota4) /4;
        String resultadoAnoLetivo = "";

        if (notaFinal >= 7) {
            resultadoAnoLetivo = "APROVADO";
        } else if(notaFinal < 7) {
            resultadoAnoLetivo = "REPROVADO";
        }

        System.out.printf("""
               \n
                      EXERCÍCIO 4 - ALUNO
                =================================
                Aluno: %s
                ---------------------------------
                Nota 1: %.2f
                Nota 2: %.2f
                Nota 3: %.2f
                Nota 4: %.2f
                ---------------------------------
                Nota final: %.2f
                =================================
                          %s
                \n
                """, this.nome, this.nota1, this.nota2, this.nota3, this.nota4, notaFinal, resultadoAnoLetivo);

    }
}
