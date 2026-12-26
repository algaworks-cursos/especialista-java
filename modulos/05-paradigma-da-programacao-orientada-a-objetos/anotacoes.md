# Anotações — Módulo 05: Mergulhando em Orientação a Objetos

## O paradigma da Programação Orientada a Objetos (POO)

Existem diferentes paradigmas de programação. 
Programação Imperativa:
- Programação Procedural
- Programação Orientada a Objetos (POO)

Programação Declarativa:
- Programação Funcional
- Programação Reativa

Na POO, modelamos o mundo real através de **objetos** que possuem características (atributos) e comportamentos (métodos).

---

## Entendendo o conceito de classes e objetos

- **Classe:** É o "molde" ou a planta arquitetônica. Define quais características e comportamentos os objetos criados a partir dela terão.
- **Objeto:** É a instância da classe. É o que "ganha vida" na memória.

*Exemplo da vida real:* A classe é o projeto de um carro, enquanto o objeto é o próprio carro na garagem.

---

## Criando uma classe com atributos

Atributos são as características (ou estado) de um objeto.

```java
public class Carro {
    String fabricante;
    String modelo;
    String cor;
    int anoFabricacao;
}
```

> 💡 O nome da classe sempre deve começar com letra maiúscula (PascalCase), enquanto os atributos devem seguir o padrão `camelCase`.

---

## Instanciando objetos

Instanciar significa criar um objeto na memória baseado em uma classe. Usamos a palavra reservada `new`.

```java
Carro meuCarro = new Carro();
```

---

## Acessando atributos de objetos

Para acessar e modificar os atributos de um objeto instanciado, utilizamos o operador ponto (`.`).

```java
meuCarro.fabricante = "Ford";
meuCarro.modelo = "Ka";
meuCarro.anoFabricacao = 2021;

System.out.println(meuCarro.modelo); // Imprime: Ka
```

---

## Conhecendo o diagrama de classes da UML

A UML (Unified Modeling Language) ajuda a desenhar e estruturar sistemas orientados a objetos. No diagrama de classes:

- O primeiro bloco é o **Nome da Classe**.
- O segundo bloco lista os **Atributos** (características).
- O terceiro bloco lista os **Métodos** (comportamentos).

---

## Composição de objetos

Composição é quando um objeto possui outro objeto como atributo. Isso cria uma relação do tipo "tem um". 

```java
public class Pessoa {
    String nome;
    String cpf;
}

public class Carro {
    String modelo;
    Pessoa proprietario; // Composição: Um carro "tem um" proprietário (Pessoa)
}
```

Acessando os dados compostos:
```java
Carro meuCarro = new Carro();
meuCarro.proprietario = new Pessoa();
meuCarro.proprietario.nome = "Gustavo";
```

> 💡 O plugin **Java Visualizer** no IntelliJ é excelente para ver como a composição fica estruturada na memória (Heap Memory)!

## Aula 05.09 - Atribuindo o objeto da composição
Quando utilizamos composição de objetos, o objeto referenciado precisa ser instanciado antes de tentarmos acessar suas propriedades, ou ocorrerá um NullPointerException.

## Aula 05.10 - Conhecendo o diagrama de classes da UML
O diagrama de classes fornece uma representação visual da estrutura do sistema. Usamos retângulos para representar classes e linhas para representar associações/composições. O StarUML é uma das ferramentas utilizadas para criá-los.


## Aula 05.11 - Valores padrão e inicialização de variáveis de instância

Em Java, quando instanciamos objetos, suas variáveis de instância recebem valores padrão automaticamente:
- Tipos primitivos numéricos (`int`, `double`, etc.): recebem o valor `0` (ou `0.0`).
- Tipo primitivo lógico (`boolean`): recebe o valor `false`.
- Tipos de referência (classes, como `String` ou `Pessoa`): recebem o valor `null`.

> 💡 Também é possível inicializar a variável diretamente na classe, por exemplo: `String fabricante = "Ford";`. Assim, todo novo objeto já nascerá com este valor, em vez do valor padrão `null`.

## Aula 05.12 - Inicialização de objetos em variáveis de instância

Para evitar problemas de `NullPointerException` ao trabalhar com composição, podemos inicializar o objeto referenciado diretamente na declaração da variável de instância:

```java
public class Carro {
    Pessoa proprietario = new Pessoa(); // O objeto é criado junto com o Carro
}
```

Desta forma, garantimos que a variável de referência não será `null` assim que o objeto principal for instanciado, facilitando a atribuição de suas propriedades de forma segura.

---

## Aula 05.13 - Caindo a ficha: variáveis referenciam objetos

Uma variável cujo tipo é uma classe **não armazena o objeto em si**, mas sim uma **referência** (o endereço de memória na Heap) para onde o objeto realmente existe.

### Principais conceitos:
- **Variáveis são como ponteiros/controles remotos:** A variável apenas aponta para o objeto na memória.
- **Múltiplas variáveis para o mesmo objeto:** Duas ou mais variáveis com nomes distintos podem apontar para a **mesma instância** de objeto.
- **Efeito compartilhado de alterações:** Quando modificamos as propriedades de um objeto através de uma referência, essa alteração é visível por qualquer outra variável que referencie esse mesmo objeto, pois o objeto modificado é um só.

```java
Pessoa pessoa1 = new Pessoa();
pessoa1.nome = "João";

Carro meuCarro = new Carro();
Carro seuCarro = new Carro();

// Ambas as propriedades apontam para o mesmo objeto na memória (referenciado por pessoa1)
meuCarro.proprietario = pessoa1;
seuCarro.proprietario = pessoa1;

// Modificando através de uma referência
meuCarro.proprietario.nome = "Sebastião";

// O valor alterado é refletido em todas as variáveis que apontam para o mesmo objeto:
System.out.println(meuCarro.proprietario.nome); // Imprime: Sebastião
System.out.println(seuCarro.proprietario.nome); // Imprime: Sebastião
System.out.println(pessoa1.nome);              // Imprime: Sebastião
```

> 💡 **Analogia:** Pense na variável como o número de um quarto de hotel ou um controle remoto. Ter duas variáveis referenciando o mesmo objeto é como ter dois controles remotos para a mesma televisão: mudar o canal por um controle altera o que o outro controle vê na tela.

---

## Aula 05.14 - Criando e invocando um método

Métodos definem os **comportamentos** (as ações) que os objetos de uma classe podem executar. Enquanto os atributos representam o *estado* (dados), os métodos representam o *comportamento*.

### Declaração de um método:
A estrutura básica de um método sem retorno e sem parâmetros:

```java
public class Carro {
    String modelo;
    int anoFabricacao;

    void calcularValorRevenda() {
        // Acesso direto aos atributos da própria instância que invocou o método
        System.out.printf("Calcular valor de revenda de: %s %d%n",
                modelo, anoFabricacao);
    }
}
```

- **Tipo de retorno (`void`):** Indica que o método executa uma ação mas não devolve nenhum resultado de volta a quem o chamou.
- **Nome do método:** Por convenção Java, usa-se *camelCase* e inicia-se com um **verbo** indicando a ação (ex: `calcularValorRevenda`, `imprimirResumo`, `acelerar`).
- **Parênteses `()`:** Delimitam a lista de parâmetros (neste primeiro momento, sem parâmetros).
- **Corpo do método `{}`:** Bloco onde ficam as instruções executadas pelo método.

### Invocação do método:
Para chamar o método, usamos a variável de referência do objeto seguida do operador ponto (`.`) e parênteses:

```java
Carro meuCarro = new Carro();
meuCarro.modelo = "HR-V";
meuCarro.anoFabricacao = 2021;

Carro seuCarro = new Carro();
seuCarro.modelo = "X6";
seuCarro.anoFabricacao = 2022;

// Invocando o método em cada objeto:
meuCarro.calcularValorRevenda(); // Imprime dados do meuCarro
seuCarro.calcularValorRevenda(); // Imprime dados do seuCarro
```

> 💡 **Contexto da Execução:** Quando um método é executado, ele tem acesso direto aos atributos da **instância específica** que o invocou (`meuCarro` acessa os valores de `meuCarro`, e `seuCarro` acessa os valores de `seuCarro`).

---

## Aula 05.15 - Implementando a lógica do método

Nesta aula, aprofundamos a implementação de regras de negócio reais dentro dos métodos da classe, combinando atributos da instância com variáveis locais e estruturas de controle.

### Principais conceitos:
- **Lógica e Regras de Negócio no Objeto:** A responsabilidade de calcular informações relativas ao objeto pertence à própria classe (ex: calcular a depreciação e valor de revenda de um `Carro`). Quem utiliza o objeto apenas invoca o método, sem precisar conhecer os detalhes do cálculo.
- **Variáveis Locais vs Atributos de Instância:**
  - **Atributos de instância** (`anoFabricacao`, `precoCompra`): guardam o estado do objeto e persistem enquanto o objeto existir na memória.
  - **Variáveis locais** (`tempoDeUsoEmAnos`, `vidaUtilEmAnos`, `valorRevenda`): são declaradas dentro do método, existem apenas durante a execução daquele método e são descartadas ao final da execução.
- **Estruturas de Controle dentro de métodos:** Uso de condicionais (`if`) para validações e ajustes de regras de negócio (ex: garantir que o valor de revenda não seja negativo após atingir a vida útil).

```java
public class Carro {
    String modelo;
    int anoFabricacao;
    double precoCompra;

    void calcularValorRevenda() {
        int tempoDeUsoEmAnos = 2026 - anoFabricacao; // cálculo com atributo da instância
        int vidaUtilEmAnos = 20;

        double valorRevenda = (precoCompra / vidaUtilEmAnos)
                * (vidaUtilEmAnos - tempoDeUsoEmAnos);

        if (valorRevenda < 0) {
            valorRevenda = 0;
        }

        System.out.printf("Tempo de uso (anos): %d%n", tempoDeUsoEmAnos);
        System.out.printf("Valor de revenda:  %6.2f%n", valorRevenda);
    }
}
```

---

## Aula 05.16 - Depurando métodos com o debugger do IntelliJ IDEA

Nesta aula foi explorado o uso prático do depurador (*debugger*) do IntelliJ IDEA para inspecionar a execução interna dos métodos, entender o fluxo de chamada e controlar a pilha de execução.

### Principais comandos de navegação:
- **Step Over (`F8`):** Avança para a próxima linha no mesmo método. Se a linha atual tiver uma chamada de método, ele executa o método por completo sem entrar nele.
- **Step Into (`F7`):** "Entra" no método invocado na linha atual, permitindo acompanhar a execução interna daquele método linha por linha.
- **Step Out (`Shift + F8`):** Conclui imediatamente o método atual e retorna o ponteiro de execução para a linha seguinte da chamada no método de origem.

### Recursos avançados de depuração de métodos:
- **Reset Frame (Drop Frame):** Permite "rebobinar" a execução de um método na pilha de chamadas (*Call Stack*). Ele descarta o frame atual e volta o ponteiro para o início da invocação do método sem precisar reiniciar a aplicação do zero.
- **Force Return:** Permite forçar o encerramento imediato do método em execução antes que ele termine o fluxo natural, permitindo ignorar o restante do código ou simular um retorno antecipado.

> 💡 **Dica Prática:** A combinação de `Step Into` para entrar em métodos de classes criadas e `Reset Frame` para retestar a lógica sem reiniciar a execução economiza muito tempo durante a depuração de regras de negócio complexas.

---

## Aula 05.17 - Métodos com retorno

Nesta aula, evoluímos a implementação de métodos substituindo o `void` por um **tipo de retorno** concreto, permitindo que o método devolva um resultado a quem o chamou.

### Principais conceitos:
- **Tipo de retorno no cabeçalho:** Em vez de `void`, declaramos o tipo exato do dado que o método devolverá (ex: `double`, `int`, `String` ou qualquer tipo de objeto).
- **A instrução `return`:**
  - Encerra imediatamente a execução do método e devolve o valor especificado para quem fez a chamada.
  - O valor retornado deve ser compatível com o tipo definido na assinatura do método.
- **Capturando e utilizando o retorno:**
  - O chamador pode armazenar o resultado em uma variável (`double valor = meuCarro.calcularValorRevenda();`).
  - Ou usar o retorno diretamente em impressões e outras expressões (`System.out.println(meuCarro.calcularValorRevenda());`).
- **Separação de responsabilidades (Cálculo vs Exibição):**
  - Métodos focados em regras de negócio não devem misturar cálculos com saída no console (`System.out.print`).
  - Ao retornar o valor, o método ganha alta reutilização, permitindo que diferentes partes do sistema usem o cálculo para finalidades distintas (exibir na tela, salvar em banco, gerar relatórios).

```java
public class Carro {
    String modelo;
    int anoFabricacao;
    double precoCompra;

    // Retorna um double em vez de imprimir diretamente
    double calcularValorRevenda() {
        int tempoDeUsoEmAnos = 2026 - anoFabricacao;
        int vidaUtilEmAnos = 20;

        double valorRevenda = (precoCompra / vidaUtilEmAnos)
                * (vidaUtilEmAnos - tempoDeUsoEmAnos);

        if (valorRevenda < 0) {
            valorRevenda = 0;
        }

        return valorRevenda; // Devolve o resultado
    }
}
```

```java
// Invocando e capturando o retorno:
Carro meuCarro = new Carro();
meuCarro.anoFabricacao = 2021;
meuCarro.precoCompra = 120000;

double valorRevendaMeuCarro = meuCarro.calcularValorRevenda();
System.out.printf("Valor de revenda: %6.2f%n", valorRevendaMeuCarro);
```

---

## Aula 05.18 - Implementando métodos menores e evitando duplicação de código

Nesta aula aprendemos a decompor métodos grandes em métodos menores, promovendo a reutilização de código e aplicando o princípio DRY (*Don't Repeat Yourself*).

### Principais conceitos:
- **Decomposição em métodos coesos:** Em vez de ter um método realizando múltiplos cálculos ou acumulando muitas responsabilidades, dividimos o problema em métodos menores, cada um com propósito único.
- **Invocação interna de métodos:** Um método pode invocar diretamente outro método da **mesma classe** sem precisar de uma variável de referência externa (ex: `calcularValorRevenda()` invoca `calcularTempoDeUsoEmAnos()`).
- **Eliminação de código duplicado (DRY):**
  - Cálculos como `2026 - anoFabricacao` estavam espalhados em vários pontos.
  - Ao centralizar em `calcularTempoDeUsoEmAnos()`, se a regra de cálculo do tempo mudar, alteramos em apenas um lugar.
- **Composição de métodos:**
  - Métodos podem reutilizar o resultado de outros para regras derivadas, por exemplo:
    ```java
    double calcularIpva() {
        return calcularValorRevenda() * 0.04;
    }
    ```
  - E métodos sem retorno (`void`) podem coordenar chamadas e saídas:
    ```java
    void imprimirResumoDepreciacao() {
        double valorRevendaMeuCarro = calcularValorRevenda();
        int tempoDeUsoMeuCarro = calcularTempoDeUsoEmAnos();

        System.out.printf("Tempo de uso (anos): %d%n", tempoDeUsoMeuCarro);
        System.out.printf("Valor de revenda: %6.2f%n", valorRevendaMeuCarro);
    }
    ```

```java
public class Carro {
    String modelo;
    int anoFabricacao;
    double precoCompra;

    void imprimirResumoDepreciacao() {
        double valorRevendaMeuCarro = calcularValorRevenda();
        int tempoDeUsoMeuCarro = calcularTempoDeUsoEmAnos();

        System.out.printf("Tempo de uso (anos): %d%n", tempoDeUsoMeuCarro);
        System.out.printf("Valor de revenda: %6.2f%n", valorRevendaMeuCarro);
    }

    double calcularIpva() {
        return calcularValorRevenda() * 0.04;
    }

    int calcularTempoDeUsoEmAnos() {
        return 2026 - anoFabricacao;
    }

    double calcularValorRevenda() {
        int tempoDeUsoEmAnos = calcularTempoDeUsoEmAnos(); // Reuso interno
        int vidaUtilEmAnos = 20;

        double valorRevenda = (precoCompra / vidaUtilEmAnos)
                * (vidaUtilEmAnos - tempoDeUsoEmAnos);

        if (valorRevenda < 0) {
            valorRevenda = 0;
        }

        return valorRevenda;
    }
}
```

---

## Aula 05.19 - Saindo do método com a cláusula return

Nesta aula aprendemos a utilizar a cláusula `return` para interromper o fluxo de execução de um método antecipadamente (*early return*), tanto em métodos com retorno quanto em métodos `void`.

### Principais conceitos:
- **`return` em métodos `void`:**
  - Em métodos que não devolvem valor (`void`), a instrução `return;` é usada de forma isolada para encerrar a execução imediatamente.
  - Muito útil como **cláusula de guarda** (*guard clause*), evitando que o restante do método seja executado caso pré-condições ou validações não sejam atendidas (ex: não imprimir depreciação se o preço de compra for menor ou igual a zero).
- **`return` antecipado em métodos com retorno:**
  - Encerra o método devolvendo um valor imediato assim que uma regra de negócio ou exceção for atendida (ex: se o tempo de uso for maior ou igual a 10 anos, o IPVA é isento e já retorna `0`).
- **Eliminação de `else` desnecessários:**
  - Ao usar o retorno antecipado, não é necessário envolver o restante do código em blocos `else`, deixando o código mais limpo, linear e legível.

```java
public class Carro {
    double precoCompra;

    // Em métodos void: sai sem devolver valor
    void imprimirResumoDepreciacao() {
        if (precoCompra <= 0) {
            System.out.println("Carro com preço de compra zerado. " +
                    "Não foi possível imprimir resumo de depreciação");
            return; // Interrompe a execução aqui
        }

        // Executa apenas se o preço for válido
        System.out.printf("Tempo de uso (anos): %d%n", calcularTempoDeUsoEmAnos());
        System.out.printf("Valor de revenda: %6.2f%n", calcularValorRevenda());
    }

    // Em métodos com retorno: devolve o valor e encerra imediatamente
    double calcularIpva() {
        int tempoDeUsoEmAnos = calcularTempoDeUsoEmAnos();

        if (tempoDeUsoEmAnos >= 10) {
            return 0; // Isenção de IPVA: encerra e devolve 0
        }

        return calcularValorRevenda() * 0.04;
    }
}
```

---

## Aula 05.20 - Métodos que retornam objetos

Em Java, um método pode retornar **apenas um único valor**. Quando precisamos devolver múltiplos dados relacionados (como resultado do cálculo, peso e altura usados), criamos uma classe para encapsular essas informações e retornamos uma **instância desse objeto**.

### Principais conceitos:
- **Tipo de retorno como classe:** No cabeçalho do método, em vez de tipos primitivos (`int`, `double`), declaramos o nome da classe do objeto que será retornado (ex: `IndiceMassaCorporal calcularIndiceMassaCorporal()`).
- **Instanciação e retorno:** Dentro do método, instanciamos o objeto com `new`, preenchemos seus atributos e retornamos a referência para ele através do `return`.
- **Agrupamento de múltiplos resultados:** Retornar um objeto permite devolver um conjunto coeso de informações de forma organizada, sem depender apenas de um único valor primitivo.
- **Navegação pelo objeto retornado:** Quem invoca o método recebe a referência do objeto criado e pode acessar diretamente qualquer um dos seus atributos (ex: `imc.resultado`, `imc.peso`, `imc.altura`).

```java
public class IndiceMassaCorporal {
    double resultado;
    double peso;
    double altura;
}
```

```java
public class Paciente {
    double altura;
    double peso;

    IndiceMassaCorporal calcularIndiceMassaCorporal() {
        IndiceMassaCorporal imc = new IndiceMassaCorporal();
        imc.resultado = peso / (altura * altura);
        imc.peso = peso;
        imc.altura = altura;

        return imc; // Retorna a referência do objeto preenchido
    }
}
```

```java
// Invocando o método e utilizando o objeto retornado:
Paciente paciente = new Paciente();
paciente.altura = 1.82;
paciente.peso = 175;

IndiceMassaCorporal imc = paciente.calcularIndiceMassaCorporal();

if (imc.resultado >= 30) {
    System.out.printf("Paciente com altura %.2f e o peso de %.2f está com obesidade%n",
            imc.altura, imc.peso);
}
System.out.printf("IMC: %.2f%n", imc.resultado);
```

---

## Aula 05.21 - Refatorando para tornar uma classe mais rica

Uma sacada muito boa dessa aula foi perceber a diferença entre uma classe que só guarda dados (tipo uma "sacola de atributos") e uma **classe mais rica**, que além de guardar os dados também sabe responder perguntas sobre eles.

### Meus insights da aula:
- **Trazer a regra de negócio para perto dos dados:** Na aula anterior, a classe `IndiceMassaCorporal` só tinha `resultado`, `peso` e `altura`. Quem precisava saber se o paciente estava com obesidade tinha que escrever `if (imc.resultado >= 30)` lá no `Principal`. Ou seja, a regra estava vazando para fora da classe que é dona daquela informação.
- **Código muito mais legível:** Olhando `if (imc.estaComObesidade())`, dá para entender na hora o que o código quer verificar, sem precisar ficar decifrando o que significa aquele número mágico `>= 30` ou `< 18.5`.
- **Manutenção centralizada:** Se essa verificação fosse usada em vários lugares do sistema e um dia o critério mudasse, eu teria que caçar todos os `>= 30` espalhados no projeto. Colocando a lógica em métodos dentro de `IndiceMassaCorporal`, mudo em um lugar só e todo o resto já fica atualizado.
- **Nomes de métodos booleanos:** Usar nomes que parecem uma pergunta (como `estaComObesidade()` e `estaAbaixoDoPesoIdeal()`) deixa o `if` fluindo quase como uma frase normal.

```java
public class IndiceMassaCorporal {
    double resultado;
    double peso;
    double altura;

    boolean estaComObesidade() {
        return resultado >= 30;
    }

    boolean estaAbaixoDoPesoIdeal() {
        return resultado < 18.5;
    }
}
```

```java
// Antes: if (imc.resultado >= 30) -> regra solta no Principal
// Depois: muito mais expressivo e orientado a objetos
if (imc.estaComObesidade()) {
    System.out.printf("Paciente com altura %.2f e o peso de %.2f está com obesidade%n",
            imc.altura, imc.peso);
}
```

> 💡 **Resumo mental:** Sempre que eu me pegar fazendo `if` comparando atributos de um objeto fora da classe dele, vale parar e pensar: *"essa regra não deveria ser um método dentro da própria classe?"*.

---

## Aula 05.22 - Discutindo nome e responsabilidade da classe

Essa aula me fez olhar para o código com uma visão mais crítica de modelagem: nem sempre o primeiro nome que a gente dá para uma classe é o que melhor representa o que ela realmente faz.

### Meus insights da aula:
- **Questionar a responsabilidade real da classe:** Antes a classe se chamava `Paciente`, mas na prática a única coisa que ela fazia era calcular o IMC. Pensando bem, faz muito mais sentido ter uma `CalculadoraImc` responsável por esse cálculo do que jogar toda lógica matemática em cima de um `Paciente` (que no futuro teria vários outros dados e responsabilidades diferentes).
- **Classe bem nomeada simplifica os métodos:** Enquanto a classe era `Paciente`, o método precisava ser longo (`paciente.calcularIndiceMassaCorporal()`) para deixar claro o que estava calculando. Quando a classe passou a se chamar `CalculadoraImc`, o contexto já diz tudo — aí o método vira simplesmente `calcular()`, ficando `calculadoraImc.calcular()`, sem redundância!
- **Nem toda classe precisa representar uma "pessoa" ou "coisa física":** Em orientação a objetos, podemos (e devemos) criar classes que representam **serviços ou ferramentas** do nosso domínio, como uma `CalculadoraImc`, para deixar cada classe focada em uma responsabilidade clara.

```java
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
```

```java
CalculadoraImc calculadoraImc = new CalculadoraImc();
calculadoraImc.altura = 1.82;
calculadoraImc.peso = 175;

IndiceMassaCorporal imc = calculadoraImc.calcular();
```

> 💡 **Resumo mental:** Se o nome da classe não combina direito com o que ela realmente faz, vale repensar o nome e a responsabilidade dela. Um bom nome de classe deixa até o nome dos métodos mais limpo e natural de ler.

---

## Aula 05.23 - Métodos com argumentos

Agora a peça da `CalculadoraImc` finalmente encaixou! Antes ela ainda guardava `peso` e `altura` como variáveis de instância, mas parando para pensar, uma calculadora não "tem" peso nem altura — ela só precisa receber esses dados na hora de fazer o cálculo.

### Meus insights da aula:
- **Menos estado desnecessário na classe:** Tirando `peso` e `altura` dos atributos de `CalculadoraImc` e recebendo-os direto no método `calcular(double peso, double altura)`, a calculadora fica muito mais limpa e fácil de reutilizar para vários cálculos diferentes sem risco de misturar dados antigos.
- **Parâmetros x Argumentos:**
  - **Parâmetros** são as variáveis declaradas na assinatura do método (`double peso, double altura`), definindo o que ele precisa receber para trabalhar.
  - **Argumentos** são os valores reais que eu passo na hora de invocar o método — podendo ser literais (`calcular(175, 1.82)`) ou variáveis (`calcular(peso, altura)`).
- **Cuidado com a ordem quando os tipos são iguais:** Como `peso` e `altura` são ambos `double`, se eu inverter a ordem na chamada (`calcular(altura, peso)`), o Java compila normalmente e calcula tudo errado! O compilador valida o tipo e a quantidade, mas quem garante a ordem certa sou eu.
- **Independência dos nomes:** O nome da variável que eu passo na chamada não precisa ser igual ao nome do parâmetro dentro do método — o que conecta um ao outro é a posição na lista.

```java
public class CalculadoraImc {

    // peso e altura agora são parâmetros do método, não atributos da classe
    IndiceMassaCorporal calcular(double peso, double altura) {
        IndiceMassaCorporal imc = new IndiceMassaCorporal();
        imc.resultado = peso / (altura * altura);
        imc.peso = peso;
        imc.altura = altura;

        return imc;
    }
}
```

```java
CalculadoraImc calculadoraImc = new CalculadoraImc();
double altura = 1.82;
double peso = 175;

// Passando os argumentos na ordem esperada (peso, altura)
IndiceMassaCorporal imc = calculadoraImc.calcular(peso, altura);
```

> 💡 **Resumo mental:** Se um dado não faz parte da identidade/estado permanente do objeto e só serve para executar uma operação específica, ele provavelmente deveria ser passado como argumento do método, e não virar atributo da classe.

---

## Aula 05.24 - Passando objetos como argumentos de métodos

Essa aula amarrou toda a evolução das aulas anteriores e deixou o design das classes muito mais redondo! Em vez de passar vários valores soltos (`double peso, double altura`), agora passamos um objeto `Paciente` inteiro como argumento para `calculadoraImc.calcular(joao)`.

### Meus insights da aula:
- **Acabou o perigo de inverter argumentos do mesmo tipo:** Antes, como `peso` e `altura` eram dois `double`, era super fácil trocar a ordem sem querer e o compilador nem reclamar. Passando um objeto `Paciente`, esse erro simplesmente deixa de existir!
- **Cada classe finalmente no seu papel certo:**
  - `Paciente`: guarda os dados que realmente pertencem ao paciente (`peso`, `altura`).
  - `CalculadoraImc`: tem a responsabilidade do cálculo (`calcular(Paciente paciente)`).
  - `IndiceMassaCorporal`: guarda o resultado e sabe interpretar se está com obesidade ou abaixo do peso ideal.
- **Assinatura mais enxuta e fácil de evoluir:** Se amanhã o cálculo precisar de novos dados do paciente (como idade ou sexo), eu só adiciono os atributos na classe `Paciente` — não preciso sair alterando a assinatura do método `calcular` e quebrando todas as chamadas no projeto.
- **Lembrando das referências (aula 05.13):** Quando passo `joao` como argumento, o parâmetro `paciente` dentro do método passa a apontar para o **mesmo objeto na memória**. Ou seja, não é criada uma cópia do objeto — ambos referenciam a mesma instância (o que é ótimo para performance, mas exige cuidado para não modificar o objeto sem querer dentro do método).

```java
public class Paciente {
    double peso;
    double altura;
}
```

```java
public class CalculadoraImc {

    IndiceMassaCorporal calcular(Paciente paciente) {
        IndiceMassaCorporal imc = new IndiceMassaCorporal();
        imc.resultado = paciente.peso / (paciente.altura * paciente.altura);
        imc.peso = paciente.peso;
        imc.altura = paciente.altura;

        return imc;
    }
}
```

```java
CalculadoraImc calculadoraImc = new CalculadoraImc();

Paciente joao = new Paciente();
joao.peso = 175;
joao.altura = 1.82;

// Passando o objeto inteiro como argumento
IndiceMassaCorporal imc = calculadoraImc.calcular(joao);
```

> 💡 **Resumo mental:** Quando um método começa a receber vários parâmetros soltos que naturalmente pertencem à mesma coisa (como peso e altura de um paciente), vale agrupar esses dados em um objeto e passar esse objeto como argumento. O código fica mais seguro, legível e fácil de manter.

---

## Aula 05.25 - 🎯 Desafio: composição de objetos e métodos

Neste desafio a ideia é construir um sistema de folha de pagamentos de forma incremental (em 3 etapas), evoluindo o código com refatorações reais — exatamente como acontece no dia a dia de um projeto.

### Etapa 1 — Implementação de método (cálculo básico de salário)
- **Foco prático:** Criar o método `calcularSalario` na classe `FolhaPagamento` recebendo 4 parâmetros (`horasNormais`, `horasExtras`, `valorHoraNormal`, `valorHoraExtra`), somando horas normais e extras e retornando o total.
- **Insights da etapa:**
  - Separar os subcálculos em variáveis locais claras (`valorHorasNormais` e `valorHorasExtras`) deixa a lógica bem mais fácil de ler (e já prepara o terreno para futuras refatorações).
  - Mesmo com tudo funcionando, dá para sentir na prática o desconforto de passar **4 números `double` seguidos** na chamada (`calcularSalario(10, 2.5, 5.50, 10.50)`): quem lê a chamada precisa conferir a assinatura para ter certeza de qual valor é qual — um ótimo gancho para refatorar usando objetos na etapa 2!
  - Boas práticas aplicadas no `Principal`: evitar abreviações de variáveis (`folhaPagamento` em vez de `fp`), inicializar a variável já no retorno e usar `printf` para formatar valores monetários.

### Etapa 2 — Passando objeto como argumento e enriquecendo classes
- **Foco prático:** Criar `Funcionario` e `ContratoTrabalho` (composição), refatorar `FolhaPagamento.calcularSalario` para receber `ContratoTrabalho` no lugar dos valores de hora e aplicar o adicional de 10% para quem tem filhos.
- **Insights da etapa:**
  - **O que vai no contrato x o que vai como parâmetro:** O valor da hora normal e da hora extra são fixos do acordo, então ficam em `ContratoTrabalho`. Já a quantidade de horas trabalhadas muda todo mês, por isso continua sendo passada como argumento para `calcularSalario(ContratoTrabalho contrato, double horasNormais, double horasExtras)`.
  - **Classes ricas na prática (delegação de pergunta):** Em vez de a `FolhaPagamento` ficar cavando `contrato.funcionario.quantidadeFilhos >= 1`, cada classe responde pela sua parte: `Funcionario.possuiFilhos()` retorna `quantidadeFilhos > 0`, `ContratoTrabalho.possuiAdicionalParaFilhos()` delega para `funcionario.possuiFilhos()`, e na folha fica só `if (contrato.possuiAdicionalParaFilhos())`.
  - **Retorno booleano direto:** Quando a expressão já gera `true`/`false` (como `quantidadeFilhos > 0`), não precisa de `if (...) return true; return false;` — dá para retornar a expressão direto.
  - **Atenção ao `+=` no acréscimo percentual e à composição:** Para adicionar 10% é `salarioCalculado += salarioCalculado * 0.10` (e não só `* 0.10`, senão substitui o salário!), além de sempre lembrar de ligar `contrato.funcionario = funcionario` para evitar `NullPointerException`.

### Etapa 3 — Composição e retorno de objeto (`Holerite`)
- **Foco prático:** Criar a classe `Holerite` (com `funcionario`, `totalHorasNormais`, `totalHorasExtras`, `valorAdicionalParaFilhos` e os métodos `calcularValorTotal()` e `imprimirDetalhes()`), refatorar `FolhaPagamento.calcularSalario` para retornar um `Holerite` preenchido e chamar `holerite.imprimirDetalhes()` no `Principal`.
- **Insights da etapa:**
  - **Retornar um objeto completo em vez de só um número:** Antes `calcularSalario` devolvia apenas um `double` solto (`1122.00`) e a gente perdia o detalhamento de quanto veio de horas normais, horas extras e adicional para filhos. Retornando um `Holerite`, o resultado já chega rico, estruturado e detalhado.
  - **Cálculo sob demanda sem atributo redundante:** Em vez de guardar um atributo `valorTotal` no `Holerite` (que poderia ficar desatualizado), `calcularValorTotal()` soma na hora os 3 valores internos (`totalHorasNormais + totalHorasExtras + valorAdicionalParaFilhos`), e o próprio método `imprimirDetalhes()` reutiliza esse cálculo.
  - **Propagar a composição corretamente:** Ao montar o `Holerite` na `FolhaPagamento`, é essencial passar `holerite.funcionario = contrato.funcionario` para que o holerite também tenha referência ao `Funcionario` na hora de imprimir o nome.

> 💡 **Resumo mental do desafio 05.25:** Olhando a evolução das 3 etapas no histórico do Git dá para ver na prática o poder da orientação a objetos: saímos de um método que recebia 4 `double`s soltos e devolvia 1 `double`, para um conjunto de classes pequenas e coesas (`Funcionario`, `ContratoTrabalho`, `FolhaPagamento` e `Holerite`), cada uma cuidando da sua própria responsabilidade!

---

## Aula 05.26 - Diagrama de classes: métodos e dependências

Nesta aula voltamos ao **StarUML** para evoluir o que já sabíamos de diagrama de classes — agora representando **métodos** (com parâmetros e tipo de retorno) e **relações de dependência** entre classes, usando como exemplo o sistema de IMC (`CalculadoraImc`, `Paciente` e `IndiceMassaCorporal`).

<br>
<div align="center">
  <em>Diagrama de classes: métodos e dependências</em><br>
  <a href="./exemplos/05-26-diagrama-de-classes-metodos-e-dependencias/diagrama-de-classes.jpg">
    <img src="./exemplos/05-26-diagrama-de-classes-metodos-e-dependencias/diagrama-de-classes.jpg" alt="Diagrama de classes: métodos e dependências" width="600">
  </a>
  <br>
  <sup>Fonte: Autoral (2026)</sup>
</div>
<br>

### Meus insights da aula:
- **Como ler um método na UML:** No terceiro bloco da classe, os métodos seguem o formato `nomeMetodo(parametro: Tipo): TipoRetorno`.
  - Em `CalculadoraImc`: `+calcular(paciente: Paciente): IndiceMassaCorporal` (não tem atributos, então o segundo bloco fica vazio!).
  - Em `IndiceMassaCorporal`: `+estaComObesidade(): boolean` e `+estaAbaixoDoPesoIdeal(): boolean` (parênteses vazios porque não recebem parâmetros, retornando `boolean`).
- **Dependência (seta tracejada) vs Associação/Composição (linha contínua):**
  - Esse foi o ponto mais legal da aula! Em `CalculadoraImc`, não existe nenhum atributo do tipo `Paciente` nem do tipo `IndiceMassaCorporal` — ela só precisa deles **durante a execução do método `calcular`**.
  - Por isso, na UML não usamos linha contínua (associação), e sim uma **seta tracejada** (dependência), que indica um vínculo mais fraco e pontual:
    - `CalculadoraImc` `- - - ->` `Paciente` (**`+usa`**): recebe um `Paciente` como parâmetro do método.
    - `CalculadoraImc` `- - - ->` `IndiceMassaCorporal` (**`+instancia`**): cria (`new`) e retorna uma instância de `IndiceMassaCorporal`.
- **O que a direção da seta significa:** A seta sai de quem **depende** e aponta para quem é **usado/instanciado**. Se amanhã `Paciente` ou `IndiceMassaCorporal` mudarem, `CalculadoraImc` pode ser afetada — mas o contrário não acontece (`Paciente` nem sabe que `CalculadoraImc` existe!).

> 💡 **Resumo mental:** Se uma classe guarda a outra como **atributo**, é associação (linha contínua). Se ela só **usa como parâmetro, variável local ou retorno** dentro de um método, é **dependência** (seta tracejada)!














