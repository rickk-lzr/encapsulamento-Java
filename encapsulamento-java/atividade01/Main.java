public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Carlos", "2026001", 18, 8.5);

        aluno.setNome("Pedro");      // Permitido
        aluno.setIdade(20);          // Permitido
        aluno.setIdade(-5);          // Negado
        aluno.setNota(9);            // Permitido
        aluno.setNota(15);           // Negado
        aluno.setNome("");           // Negado

        aluno.exibirInformacoes();
    }
}