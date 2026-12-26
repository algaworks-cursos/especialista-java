public class FolhaPagamento {

    double calcularSalario(ContratoTrabalho contrato, double horasNormais, double horasExtras) {

        double valorHorasNormais =  horasNormais * contrato.valorHoraNormal;
        double valorHorasExtras = horasExtras * contrato.valorHoraExtra;

        double salarioCalculado = valorHorasNormais + valorHorasExtras;

        if (contrato.possuiAdicionalParaFilhos()) {
            salarioCalculado += salarioCalculado * 0.10;
        }
        return salarioCalculado;
    }

}
