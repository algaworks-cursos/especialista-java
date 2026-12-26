public class Principal {

    public static void main(String[] args) {
        FolhaPagamento folhaPagamento = new FolhaPagamento();

        double salarioDevido = folhaPagamento.calcularSalario(10, 2.5, 5.50, 10.50);

        System.out.printf("Salário devido: R$ %.2f%n", salarioDevido);
    }

}
