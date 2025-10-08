package Questão6;

public class Test {
    public static void main(String[] args) {

        Professor prof1 = new Professor("BRKsEDU");
        Professor prof2 = new Professor("Alanzoka");

        Turma turma1 = new Turma("A305", prof1);

        turma1.resumo();

        turma1.setProfessor(prof2);

        turma1.resumo();
    }
}
