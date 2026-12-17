public class CalculadoraImc {
    double altura;
    double peso;

    IndiceMassaCorporal calcular() {
        IndiceMassaCorporal imc = new IndiceMassaCorporal();
        imc.resultado = peso / (altura * altura);
        imc.peso = peso;
        imc.altura = altura;

        return imc;
    }
}
