public class Aluno {
    private String nome;
    private final String matricula;
    private int idade;
    private double nota;

    public Aluno(String nome, String matricula, int idade, double nota) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Nome inválido na criação. Definindo como 'Sem nome'.");
            this.nome = "Sem nome";
        } else {
            this.nome = nome.trim();
        }

        this.matricula = matricula;

        if (idade <= 0) {
            System.out.println("Idade inválida na criação. Definindo como 1.");
            this.idade = 1;
        } else {
            this.idade = idade;
        }

        if (nota < 0 || nota > 10) {
            System.out.println("Nota inválida na criação. Definindo como 0.0.");
            this.nota = 0.0;
        } else {
            this.nota = nota;
        }
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getIdade() {
        return idade;
    }

    public double getNota() {
        return nota;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Operação negada: o nome não pode ser vazio ou nulo.");
            return;
        }
        this.nome = nome.trim();
    }

    public void setIdade(int idade) {
        if (idade <= 0) {
            System.out.println("Operação negada: a idade deve ser maior que zero.");
            return;
        }
        this.idade = idade;
    }

    public void setNota(double nota) {
        if (nota < 0 || nota > 10) {
            System.out.println("Operação negada: a nota deve estar entre 0 e 10.");
            return;
        }
        this.nota = nota;
    }

    public void exibirInformacoes() {
        System.out.printf("Aluno: %s, matrícula %s, idade %d e nota %.1f%n",
                nome, matricula, idade, nota);
    }
}