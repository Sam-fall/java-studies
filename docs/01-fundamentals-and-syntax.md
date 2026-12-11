### 01. Fundamentos e Sintaxe

- [x] 00 a 09: Setup, Compilação Manual, IntelliJ, Pacotes e Comentários
- [x] 10 a 14: Tipos Primitivos, Tamanho em Memória, Casting e Strings Básicas
- [x] 15 a 19: Operadores Aritméticos, Relacionais, Lógicos (AND/OR) e Atribuição
- [x] 20 a 26: Estruturas Condicionais (`if`, `else if`, Operador Ternário, `switch`)
- [x] 27 a 31: Estruturas de Repetição (`while`, `do-while`, `for`, `break`, `continue`)
- [x] 32 a 38: Arrays Unidimensionais, Multidimensionais, Inicialização e Foreach

---

### aula 08

- Package

O uso de package é importe para quando estamos trabalhando com múltiplas class, quando chamamos uma class usamos
``<nome_package>.<nome_da_class>``, com isso é possível ter class com os mesmos nomes (desde que esteja em package
diferentes)

### aula 09

- Comentário

Unica linha: //

Múltiplas linhas: /**/

- Javadoc:

```` java
/**
/* Javadoc aceita marcação em HTML
/* ex: <br></>
/*
*/ 
````
---

### Aula 10 e 11

Ao invent de escrever ``public static void main(String[] args){}``, podemos escrever apenas ``psvma`` e aperta tab.
Obs.: a partir do Java 25 o Intellij não usa o ``public``, pois deixou de ser exigido pela JVM, gerando apenas
``static void main(String[] args){}``, sem o public o método recebe o acesso _package-private_ para outras classes do
código

Shift + 10 = executa código

- Tipos primitivos:

No java temos:

| **Tipo**      | **Tamanho em Bits** | **Tamanho em Bytes** | **Valor Padrão** | **Intervalo de Valores / Observação**                  |
|:--------------|:--------------------|:---------------------|:-----------------|:-------------------------------------------------------|
| **`byte`**    | **8 bits**          | 1 byte               | `0`              | -128 a 127                                             |
| **`short`**   | **16 bits**         | 2 bytes              | `0`              | -32.768 a 32.767                                       |
| **`int`**     | **32 bits**         | 4 bytes              | `0`              | -2.147.483.648 a 2.147.483.647                         |
| **`long`**    | **64 bits**         | 8 bytes              | `0L`             | -9.223.372.036.854.775.808 a 9.223.372.036.854.775.807 |
| **`float`**   | **32 bits**         | 4 bytes              | `0.0f`           | Ponto flutuante de precisão simples (padrão IEEE 754)  |
| **`double`**  | **64 bits**         | 8 bytes              | `0.0d`           | Ponto flutuante de precisão dupla (padrão IEEE 754)    |
| **`char`**    | **16 bits**         | 2 bytes              | `'\u0000'`       | Caractere Unicode sem sinal (0 a 65.535)               |
| **`boolean`** | **Não definido***   | —                    | `false`          | Armazena apenas `true` ou `false`                      |

Esses valores são fixo independente da arquitetura do computador usado, diferente de linguagens como C ou C++, onde por
ex. o int pode variar de tamanho dependendo do processador ou do sistema operacional, a JVM garante o mesmo tamanho
exato em qualquer máquina para manter a portabilidade ("escreva uma vez, rode em qualquer lugar").

No caso do tipo boolean, ele não tem o tamanho definido, pois pode variar dependendo da implementação da JVM e da
arquitetura do processador. Apesar de o boolean representar logicamente apenas 1 bit (0 ou 1), os processadores atuais
(como x86 ou ARM) não conseguem ler ou processar um único bit isolado na memória. Sendo o menor espaço endereçável pela
CPU de 1 byte (8 bits) e as operações internas mais rápidas feitas em blocos de 32 bits, a JVM adapta o tamanho do
boolean para ganhar desempenho e economizar memória:

• Em variáveis locais (dentro de métodos): ela geralmente usa 32 bits (tratando o boolean como um int), pois é o formato
mais rápido para a pilha de execução da JVM.

• Em arrays (boolean[ ]) ou atributos de classes: ela compacta o valor para 1 byte (8 bits), evitando desperdício de
memória RAM quando há muitos valores armazenados.
Dessa forma, a especificação do Java deixa o tamanho em aberto de propósito para que a JVM escolha a melhor abordagem
para o hardware sem perder velocidade.

---

### Aula 12 a 14

- Tipos padrões literais:
    - Números sem ponto decimal (ex: 100, -5, 0): são sempre ``int`` por padrão
    - Números com ponto decimal (ex: 10.5, 100.0): são sempre ``double`` por padrão
    - Caractere entre aspas simples (ex 'A', '\u0041'): é sempre ``char``
    - Palavra-chave lógica (true ou false): são se,pre ``boolean``

Quando é feito: ``double a = 100`` a variável a esta recebendo um tipo ``int`` com isso o Java pega esse valor e
converte para o tipo ``double`` que é ``100.0``.

- Wideing e narrowing

O processo de conversão automática de tipos primitivos se chama Widening, que ocorre quando convertemos um tipo menor
(ou de menor alcance) para um tipo maior (ex.: int para long ou double). Quando a conversão é o oposto (de um tipo maior
para um menor), o processo se chama Narrowing e exige o cast manual, podendo causar perda de casas decimais
(truncamento) ou valores inesperados (overflow) caso o número ultrapasse o limite suportado pelo tipo de destino. Esse
processo pode acontecer em 2 momentos, durante a compilação onde o compilador pega o valor literal e faz a conversão no
processo de compilação e quando não é um valor literal, que esta declarado no código como ``doublo a = 100`` que já
sabemos que temos que converter um literal int para double, nesse cenário onde temos uma variável dinâmica, que não
sabemos o que seja (ex: um valor digitado pelo usuário), essa conversão vira uma instrução para a CPU converte 

- String

A String não um tipo primitivo ela é um objeto imutável que representa uma sequência de caracteres

- É um objeto (tipo de refêrencia): Diferente do int ou char (que são tipos primitivos e guardam apenas o dado bruto), String é uma classe do pacote java.lang. Por isso que, ela começa com letra maiúscula e possui dezenas de métodos prontos (.toUpperCase(), .contains(), .split(), etc.)  

- É imutável: Uma vez criada na memória, o conteúdo interno de uma String nunca muda. Se for feito ``nome = nome.toUpperCase();`` o Java não altera a palavra original, ele cria um objeto String na memória com as letras maiúsculas e faz a variável apontar para o novo objeto

- Encapsula o armazenamento: Ela esconde como os dados estão guardados (hoje em dia, um vetor byte privado) para garantir segurança e economia de memória, impedindo que o programador corrompa o texto acidentalmente.

---

### Aula 15 a 19

- Operadores Aritméticos e Concatenação

Realizam operações matemáticas básicas:

| Operador | Descrição | Exemplo |
| :---: | :--- | :--- |
| `+` | Soma ou concatenação de texto | `10 + 20` |
| `-` | Subtração | `20 - 10` |
| `*` | Multiplicação | `10 * 2` |
| `/` | Divisão | `10 / (double) 20` |
| `%` | Módulo (resto da divisão) | `20 % 2` |

- Pontos de atenção:
  - Divisão entre inteiros: Dividir dois valores `int` (ex.: `10 / 20`) resulta em um `int` (`0`), mesmo que o resultado seja armazenado em uma variável `double` (`0.0`).
  - Soma vs. Concatenação (`+`): O Java avalia expressões da esquerda para a direita. Enquanto encontra números, ele soma; ao encontrar uma `String`, passa a concatenar:
  ```java
  System.out.println(1 + 1 + "1" + 1); // Saída: "211"
  ```
- Operadores Relacionais (Comparação)

Comparam dois valores e **retornam um resultado `boolean`** (`true` ou `false`):

`>` (maior que) e `>=` (maior ou igual a)

`<` (menor que) e `<=` (menor ou igual a)

`==` (igual a — diferente de `=`, que é atribuição)

`!=` (diferente de)

- Operadores Lógicos

Combinam expressões booleanas e retornam `true` ou `false`:

| Operador | Nome | Comportamento |
| :---: | :--- | :--- |
| `&&` | **AND** (E) | Retorna `true` apenas se **todas** as condições forem verdadeiras. |
| `\|\|` | **OR** (OU) | Retorna `true` se **pelo menos uma** condição for verdadeira. |
| `!` | **NOT** (NÃO) | Inverte o valor lógico (`!true` vira `false`). |
| `^` | **XOR** (OU exclusivo) | Retorna `true` apenas quando os operandos têm valores diferentes. |
| `&` / `\|` | **AND / OR simples** | Avaliam todas as condições até o fim, sem curto-circuito. |

> **Curto-circuito:** Os operadores `&&` e `||` interrompem a verificação assim que o resultado final já pode ser determinado (por exemplo, se a primeira condição de um `&&` for `false`, a segunda nem é avaliada).



- Operadores de Atribuição

Atribuem ou atualizam o valor de uma variável de forma abreviada:

```java
double bonus = 1800;
bonus += 1000; // Equivale a: bonus = bonus + 1000
bonus -= 1000; // Equivale a: bonus = bonus - 1000
bonus *= 2;    // Equivale a: bonus = bonus * 2
bonus /= 2;    // Equivale a: bonus = bonus / 2
bonus %= 2;    // Equivale a: bonus = bonus % 2
```

- Operadores de Incremento e Decremento

Adicionam (`++`) ou subtraem (`--`) `1` do valor da variável. A posição do operador altera a ordem de execução:

* **Pós-fixado (`contador++` / `contador--`):** Primeiro usa o valor atual da variável na instrução (como no `System.out.println`) e **depois** altera o valor.
* **Pré-fixado (`++contador` / `--contador`):** Primeiro altera o valor da variável e **depois** executa a instrução com o valor já atualizado.

---

### Aula 20 a 26

- `if`, `else if` e `else`

  - O valor dentro do `if` deve ser obrigatoriamente um resultado do tipo `boolean`.
  - É possível executar uma única instrução no `if` sem fazer uso de `{ }` (ex.: `if (true) System.out.println("Dentro do if");`).
  - Não pode ter um `else` sem um `if`.
  - **Clean Code:** Extrair a condição para uma variável `boolean` (ex.: `boolean isMaiorIdade = idade >= 18;`) tem o mesmo desempenho, mas traz uma abordagem melhor, principalmente caso as regras de negócio cresçam ou sejam reutilizadas em outra parte do código.
  - **Escopo local e inicialização:** Em escopos locais (dentro de métodos), não se pode usar uma variável sem que ela seja inicializada antes. Se tirarmos o último `else` de um encadeamento `if - else if`, ocorre erro de compilação pela possibilidade de não atribuir nenhum valor à variável. Uma solução é inicializá-la antes (ex.: `String categoria = "";`) e apenas sobrescrever o valor.

```java
int idade = 20;

if (true) { // O valor dentro do if deve ser obrigatoriamente um resultado do tipo boolean
    System.out.println("Dentro do if");
}

// Formato "clean code"
boolean isMaiorIdade = idade >= 18;
if (isMaiorIdade) {
    System.out.println("Maior de idade");
} else { // não pode ter um else sem um if
    System.out.println("Menor de idade");
}

// Exemplo com else if e inicialização de variável local
int idadeAtleta = 16;
boolean isCategoriaInfantil = idadeAtleta < 15;
boolean isCategoriaJuvenil = idadeAtleta >= 15 && idadeAtleta < 18;
String categoria = ""; // inicializada para evitar erro de compilação caso não haja else

if (isCategoriaInfantil) {
    categoria = "Categoria Infantil";
} else if (isCategoriaJuvenil) {
    categoria = "Categoria Juvenil";
} else {
    categoria = "Categoria Adulta";
}
System.out.println(categoria);
```

- Operador Ternário

  - Sintaxe: `(condicao) ? verdadeiro : falso`
  - O tipo de retorno deve corresponder ao tipo da variável que vai receber o resultado (ex.: se `resultado` é uma `String`, deve receber uma `String` como resultado; o mesmo vale para os outros tipos).

```java
double salario = 3000;
String mensagemDoar = "Eu vou doar 500 pro DevDojo";
String mensagemNaoDoar = "Ainda não tenho condições, mas vou ter!";

// (condicao) ? verdadeiro : falso
String resultado = salario > 5000 ? mensagemDoar : mensagemNaoDoar;

System.out.println(resultado);
// ou direto no print:
System.out.println(salario > 5000 ? mensagemDoar : mensagemNaoDoar);
```

- `switch-case`

  - Valores que o `switch` aceita: `char`, `int`, `byte`, `short`, `enum` e `String`.
  - **`break`:** Se não colocar o `break`, ele vai executar todos os `case`s (incluindo o `default`) que estiverem em sequência, mesmo depois de já ter achado o `case` certo. Com o `break`, após entrar no `case` e executar o conteúdo, ele sai do `switch-case`.
  - **`default`:** Opção executada caso nenhum `case` corresponda ao valor de entrada do `switch`.
  - **Agrupamento sem `break`:** É possível omitir o `break` em alguns `case`s de propósito para que múltiplos valores executem o mesmo bloco de código.

```java
byte dia = 5;

switch (dia) {
    case 1:
        System.out.println("Domingo");
        break;
    case 2:
        System.out.println("Segunda-feira");
        break;
    case 3:
        System.out.println("Terça-feira");
        break;
    case 4:
        System.out.println("Quarta-feira");
        break;
    case 5:
        System.out.println("Quinta-feira");
        break;
    case 6:
        System.out.println("Sexta-feira");
        break;
    case 7:
        System.out.println("Sábado");
        break;
    default: // Opção caso nenhum case corresponda ao valor de entrada do switch
        System.out.println("Opção inválida");
}

// Exemplo de switch-case sem break em alguns cases (agrupamento)
byte diaSemana = 7;

switch (diaSemana) {
    case 1:
    case 7:
        System.out.println("fim de semana");
        break;
    case 2:
    case 3:
    case 4:
    case 5:
    case 6:
        System.out.println("dia útil");
        break;
    default:
        System.out.println("Opção inválida");
````

---

### Aula 27 a 31

- `while`

  - Executa o bloco enquanto a condição booleana for verdadeira. Se a condição já iniciar falsa, o bloco não roda nenhuma vez; é obrigatório alterar o estado da variável dentro do laço para evitar um loop infinito.

```java
// while (condicao) { ... }
int count = 0;

while (count < 10) {
    System.out.println(++count);
}
```

- `do-while`

  - Semelhante ao `while`, mas verifica a condição apenas no final garantindo que o bloco seja executado **pelo menos uma vez**, mesmo com a condição falsa.

```java
// do { ... } while (condicao);
int count = 12;

do {
    System.out.println("Dentro do do-while");
} while (count < 10);
```

- `for`

  - Estrutura voltada para contagens e trabalho com índices. Divide-se em três partes separadas por `;`: inicialização da variável, condição booleana de parada e incremento/alteração do valor.

```java
// for (inicializacao; condicao; incremento) { ... }
for (int i = 0; i < 10; i++) {
    System.out.println("For " + i);
}
```

- `break`

  - Interrompe a execução e sai imediatamente do laço de repetição (ou `switch`), evitando processamento desnecessário. Só pode ser utilizado dentro de um loop ou `switch`.

```java
int valorMax = 50;

for (int i = 0; i <= valorMax; i++) {
    if (i > 25) {
        break; // sai do laço for
    }
    System.out.println(i);
}
```

- `continue`

  - Faz o oposto do `break`: ignora tudo o que está abaixo dele na iteração atual e volta imediatamente para o início do laço, avançando para a próxima iteração.

```java
double valorTotal = 30000;

for (int parcela = (int) valor
````

---

### Aula 32 a 38

- Arrays Unidimensionais (Declaração, Valores Padrão e `.length`)

  - Arrays são objetos em memória (variável do tipo referência) com **tamanho fixo** e índices começando em `0` (acessar um índice inexistente lança exception erro: `ArrayIndexOutOfBoundsException`).
  - **Valores padrão:** `0` (`byte`, `short`, `int`, `long`), `0.0` (`float`, `double`), `'\u0000'` (`char`), `false` (`boolean`) e `null` (`String` e tipos referência). Diferente das variáveis locais (que exigem inicialização manual), as posições de um array sempre recebem esses valores automaticamente  a mesma regra aplicada aos atributos de classe.
  - A propriedade `.length` retorna o tamanho do array para evitar valores fixos nos laços.

```java
// tipo[] nome = new tipo[tamanho];
String[] nomes = new String[3];
nomes[0] = "Goku";
nomes[1] = "Kurosaki";
nomes[2] = "Luffy";

for (int i = 0; i < nomes.length; i++) {
    System.out.println(nomes[i]);
}
```

- Formas de Inicialização

  - Além de definir o tamanho previamente, é possível inicializar o array já passando os valores diretamente (o tamanho é calculado automaticamente).

```java
int[] numeros1 = new int[3];
int[] numeros2 = {1, 2, 3, 4, 5};
int[] numeros3 = new int[]{5, 4, 3, 2, 1};
```

- `foreach`

  - Versão simplificada do `for` para percorrer todos os elementos do array usando uma variável local do mesmo tipo dos valores armazenados. Não oferece acesso aos índices.

```java
// for (tipo elemento : array) { ... }
int[] numeros = {1, 2, 3, 4, 5};

for (int num : numeros) {
    System.out.println(num);
}
```

- Arrays Multidimensionais

  - São arrays de arrays: cada posição do array base guarda uma referência para outro array.
  - Para percorrer, usa-se laços aninhados: no `for` tradicional usa-se `array[i].length`, e no `foreach` o primeiro laço recebe um array como referência (`int[] arrBase`).

```java
// tipo[][] nome = new tipo[tamanhoBase][tamanhoInterno];
int[][] dias = new int[3][3];
dias[0][0] = 31;
dias[0][1] = 28;
dias[0][2] = 31;

// Com for tradicional
for (int i = 0; i < dias.length; i++) {
    for (int j = 0; j < dias[i].length; j++) {
        System.out.println(dias[i][j]);
    }
}

// Com foreach
for (int[] arrBase : dias) {
    for (int num : arrBase) {
        System.out.println(num);
    }
}
```

- Inicialização de Arrays Multidimensionais

  - Apenas o tamanho do array base (primeiro colchete) é obrigatório na criação; os arrays internos podem ter tamanhos diferentes entre si ou serem inicializados diretamente com chaves aninhadas.

```java
int[][] arrayInt = new int[3][];
arrayInt[0] = new int[2];
arrayInt[1] = new int[]{1, 2, 3};
arrayInt[2] = new int[]{1, 2, 3, 4, 5, 6};

// Inicialização direta
int[][] arrayInt2 = {{0, 0}, {1, 2, 3}, {1, 2, 3, 4, 5, 6}};
```

---