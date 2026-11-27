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
