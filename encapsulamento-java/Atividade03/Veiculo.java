public class Veiculo {
    private String modelo;
    private final String placa;
    private double valorDiaria;
    private boolean disponivel;

    public Veiculo(String modelo, String placa, double valorDiaria) {
        this.modelo = modelo;
        this.placa = placa;
        this.valorDiaria = valorDiaria;
        this.disponivel = true;
    }

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria <= 0) {
            System.out.println("Valor de diária inválido! Mantendo o valor anterior.");
            return;
        }
        this.valorDiaria = valorDiaria;
    }

    public void alugar() {
        if (!disponivel) {
            System.out.println("Veículo já está alugado!");
            return;
        }
        disponivel = false;
    }

    public void devolver() {
        if (disponivel) {
            System.out.println("Veículo já está disponível!");
            return;
        }
        disponivel = true;
    }

    public double calcularLocacao(int dias) {
        if (dias <= 0) {
            System.out.println("Quantidade de dias inválida!");
            return 0;
        }
        return valorDiaria * dias;
    }

    public void exibirInformacoes() {
        String status = disponivel ? "disponível" : "alugado";
        System.out.printf(
            "%s, %s, diária R$ %.2f e %s.%n",
            modelo, placa, valorDiaria, status
        );
    }
}