package Questão6;
 
public class Turma {
    private String codigo;
    private Professor professor;

    public Turma(String codigo, Professor professor) {
        this.codigo = codigo;
        this.professor = professor;
    }

    public void setProfessor(Professor p) {
        this.professor = p;
    }

    public void resumo() {
        System.out.println("Código da Turma: " + codigo);
        if (professor != null) {
            System.out.println("Professor: " + professor.getNome());
        } else {
            System.out.println("Professor: (nenhum)");
        }
        
    }
}

