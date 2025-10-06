public class Main {
    public static void main(String[] args) {
       
        Pessoa p1 = new Pessoa("Ana", 22, "F", 0); 
        p1.fazerAniver(); 
       
        Aluno a1 = new Aluno("Pedro", 26, "M", 0, 1001, "ADS"); 
        a1.cancelarMatr(); 
        System.out.println("Aluno: " + a1.getNome() + " | Idade: " + a1.getIdade() + " | Matrícula: " + a1.getMatr());
       
        Professor prof1 = new Professor("Maria", 35, "F", 0, "POO", 5000.00);
        prof1.receberAum(500.00f);
        System.out.println("Professor: " + prof1.getNome() + " | Salário: R$ " + prof1.getSalario());
        
        Funcionario f1 = new Funcionario("Carlos", 40, "M", 0, "Secretaria", true);
        f1.MudarTrabalho();
        System.out.println("Funcionário: " + f1.getNome() + " | Trabalhando: " + f1.isTrabalhando());
        f1.MudarTrabalho(); 
        System.out.println("Funcionário: " + f1.getNome() + " | Trabalhando: " + f1.isTrabalhando());
    }
}