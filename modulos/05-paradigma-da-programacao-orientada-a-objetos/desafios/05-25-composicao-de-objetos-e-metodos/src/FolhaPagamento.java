public class FolhaPagamento {

    Holerite calcularSalario(ContratoTrabalho contrato, double horasNormais, double horasExtras) {
        Holerite holerite = new Holerite();

        holerite.totalHorasNormais =  horasNormais * contrato.valorHoraNormal;
        holerite.totalHorasExtras = horasExtras * contrato.valorHoraExtra;
        holerite.funcionario = contrato.funcionario;

        double subtotal = holerite.totalHorasNormais + holerite.totalHorasExtras;

        if (contrato.possuiAdicionalParaFilhos()) {
            holerite.valorAdicionalParaFilhos = subtotal * 0.10;
        }
        return holerite;
    }

}
