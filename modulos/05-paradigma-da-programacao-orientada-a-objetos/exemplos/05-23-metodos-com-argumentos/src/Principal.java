public class Principal {
    public static void main(String[] args) {
        CalculadoraImc calculadoraImc = new CalculadoraImc();
//        calculadoraImc.altura = 1.82;
//        calculadoraImc.peso = 175;
        double altura = 1.82;
        double peso = 175;

//        IndiceMassaCorporal imc = calculadoraImc.calcular(175, 1.82);
        IndiceMassaCorporal imc = calculadoraImc.calcular(peso, altura);

        if (imc.estaComObesidade()) {
            System.out.printf("Paciente com altura %.2f e o peso de %.2f " +
                    "está com obesidade%n", imc.altura, imc.peso);
        }

        System.out.printf("IMC: %.2f%n", imc.resultado);
    }
}
