public class Principal {

    public static void main(String[] args) {
        FolhaPagamento folhaPagamento = new FolhaPagamento();
        Funcionario funcionario = new Funcionario();

        funcionario.nome = "João";
        funcionario.quantidadeFilhos = 2;

        ContratoTrabalho contrato = new ContratoTrabalho();
        contrato.funcionario = funcionario;
        contrato.valorHoraExtra = 10;
        contrato.valorHoraNormal = 100;

        double salarioDevido = folhaPagamento.calcularSalario(contrato,10, 2);

        System.out.printf("Salário devido: R$ %.2f%n", salarioDevido);
    }

}
