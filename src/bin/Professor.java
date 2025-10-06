public class Professor extends Pessoa {
    private String Especialidade;
    private double Salario;

public Professor(String nome, int idade, String sexo, int aniversario, String especialidade, double salario) {
        super(nome, idade, sexo, aniversario);
        this.Especialidade = especialidade;
        this.Salario = salario;
}
 public void receberAum(float aumento) {
        this.Salario += aumento;
        System.out.println("Salário de " + this.getNome() + " aumentado para R$ " + this.Salario);
}
    public String getEspecialidade() {
        return Especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.Especialidade = especialidade;
    }

    public double getSalario() {
        return Salario;
    }

    public void setSalario(float salario) {
        this.Salario = salario;
    }
}