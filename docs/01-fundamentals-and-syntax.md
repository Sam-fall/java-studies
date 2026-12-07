### 01. Fundamentos e Sintaxe

- [x] 00 a 09: Setup, Compilação Manual, IntelliJ, Pacotes e Comentários
- [x] 10 a 14: Tipos Primitivos, Tamanho em Memória, Casting e Strings Básicas
- [ ] 15 a 19: Operadores Aritméticos, Relacionais, Lógicos (AND/OR) e Atribuição
- [ ] 20 a 26: Estruturas Condicionais (`if`, `else if`, Operador Ternário, `switch`)
- [ ] 27 a 31: Estruturas de Repetição (`while`, `do-while`, `for`, `break`, `continue`)
- [ ] 32 a 38: Arrays Unidimensionais, Multidimensionais, Inicialização e Foreach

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

/**

\* Javadoc aceita marcação em HTML

\*

\*

*/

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
