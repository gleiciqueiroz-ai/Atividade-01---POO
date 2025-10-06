public class Pessoa {
   private String Nome;
    private int Idade;
    private String Sexo;
    private int Aniversario;

    public void fazerAniver() {
        this.Idade++;
        System.out.println("Felz Aniversário!" + this.Nome + "fez" + this.Idade + "Parabéns!");
    }

    public Pessoa(String nome, int idade, String sexo, int aniversario) 
    {
        this.Nome = nome;
        this.Idade = idade;
        this.Sexo = sexo;
        this.Aniversario = aniversario;
    }
    public String getNome() {
        return Nome;
    }
    public void setNome(String nome) {
        this.Nome = nome;
    }
    public int getIdade() {
        return Idade;
    }
    public void setIdade(int idade) {
        this.Idade = idade;
    }
    public String getSexo() {
        return Sexo;
    }
    public void setSexo(String sexo) {
        this.Sexo = sexo;
    }
}

