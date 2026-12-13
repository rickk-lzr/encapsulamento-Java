public class Funcionario {
    private String nome;
    private String cargo;
    private double salario;
    private final String matricula;

    public Funcionario(String nome, String cargo, double salario, String matricula) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    public double getSalario() {
        return salario;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Nome inválido! Mantendo o valor anterior.");
            return;
        }
        this.nome = nome;
    }

    public void setCargo(String cargo) {
        if (cargo == null || cargo.trim().isEmpty()) {
            System.out.println("Cargo inválido! Mantendo o valor anterior.");
            return;
        }
        this.cargo = cargo;
    }

    public void aumentarSalario(double percentual) {
        if (percentual <= 0) {
            System.out.println("Percentual inválido! Salário mantido.");
            return;
        }
        this.salario += this.salario * (percentual / 100.0);
    }

    public double calcularSalarioAnual() {
        return this.salario * 12;
    }

    public void exibirInformacoes() {
        System.out.printf(
            "Nome: %s | Cargo: %s | Matrícula: %s | Salário: R$ %.2f | Anual: R$ %.2f%n",
            nome, cargo, matricula, salario, calcularSalarioAnual()
        );
    }
}