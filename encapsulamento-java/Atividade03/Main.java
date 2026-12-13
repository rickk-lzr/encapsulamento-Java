public class Main {
    public static void main(String[] args) {
        Veiculo veiculo = new Veiculo("Fiat Uno", "ABC1D23", 120.0);

        veiculo.alugar();
        veiculo.alugar();

        System.out.printf("Locação 5 dias: R$ %.2f%n", veiculo.calcularLocacao(5));

        veiculo.devolver();
        veiculo.devolver();

        veiculo.setValorDiaria(-50);
        veiculo.setValorDiaria(150);

        veiculo.exibirInformacoes();
    }
}