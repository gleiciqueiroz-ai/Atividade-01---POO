public class Funcionario extends Pessoa {
    private String Setor;
    private boolean Trabalhando;

public Funcionario(String nome, int idade, String sexo, int aniversario, String setor, boolean trabalhando) {
        super(nome, idade, sexo, aniversario);
        this.Setor = setor;
        this.Trabalhando = trabalhando;
}
    public void MudarTrabalho(){
        this.Trabalhando = !this.Trabalhando;
        String status = this.Trabalhando ? "agora está trabalhando" : "agora está de folga";
        System.out.println(this.getNome() + " " + status + ".");
}
    public String getSetor() {
        return Setor;
    }

    public void setSetor(String setor) {
        this.Setor = setor;
    }

    public boolean isTrabalhando() {
        return Trabalhando;
    }

    public void setTrabalhando(boolean trabalhando) {
        this.Trabalhando = trabalhando;
    }
}