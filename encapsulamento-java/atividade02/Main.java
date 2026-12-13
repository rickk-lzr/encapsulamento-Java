public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("Mariana", "Desenvolvedora", 3000.0, "F001");

        funcionario.aumentarSalario(10);
        funcionario.aumentarSalario(-20);
        funcionario.setCargo("Analista");
        funcionario.setCargo("");

        funcionario.exibirInformacoes();
    }
}