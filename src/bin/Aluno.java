
public class Aluno extends Pessoa {
    private int Matricula;
    private String Curso;

    public Aluno(String nome, int idade, String sexo, int aniversario, int matricula, String cruso) {
        super(nome, idade, sexo, aniversario);
        this.Matricula = matricula;
        this.Curso = Curso;
    }
public void cancelarMatr() {
        this.Matricula = 0;
        System.out.println("Matrícula de " + this.getNome() + " cancelada. Por favor, regularize sua situação.");
    }
    public int getMatr() {
        return Matricula;
    }
    public void setMatr(int matr) {
        this.Matricula = matr;
    }
    public String getCurso() {
        return Curso;
    }
    public void setCurso(String curso) {
        this.Curso = curso;
    }
}