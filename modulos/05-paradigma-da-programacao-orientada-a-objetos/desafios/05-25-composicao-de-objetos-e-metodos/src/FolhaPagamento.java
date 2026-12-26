public class FolhaPagamento {

    double calcularSalario(double horasNormais, double horasExtras,
                           double valorHoraNormal, double valorHoraExtra) {
        double valorHorasNormais = horasNormais * valorHoraNormal;
        double valorHorasExtras = horasExtras * valorHoraExtra;

        return valorHorasNormais + valorHorasExtras;
    }

}
