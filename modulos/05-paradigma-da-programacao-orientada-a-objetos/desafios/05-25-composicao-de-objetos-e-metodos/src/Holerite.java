public class Holerite {
    Funcionario funcionario;
    double totalHorasNormais;
    double totalHorasExtras;
    double valorAdicionalParaFilhos;

    double calcularValorTotal() {
        return totalHorasNormais + totalHorasExtras + valorAdicionalParaFilhos;
    }

    void imprimirDetalhes() {
        System.out.println("========================================");
        System.out.println("|               HOLERITE               |");
        System.out.println("========================================");
        System.out.printf("Nome: %s%n", funcionario.nome);
        System.out.printf("Valor horas normais: R$ %.2f%n", totalHorasNormais);
        System.out.printf("Valor horas extras: R$ %.2f%n", totalHorasExtras);
        System.out.printf("Valor adicional para filhos: R$ %.2f%n", valorAdicionalParaFilhos);
        System.out.println("----------------------------------------");
        System.out.printf("TOTAL: R$ %.2f%n", calcularValorTotal());
        System.out.println("========================================");
    }

}
