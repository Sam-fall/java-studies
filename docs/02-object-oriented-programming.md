### 02. Orientação a Objetos
- [x] 39 a 43: Classes, Atributos, Coesão e Referência de Objetos
- [x] 44 a 53: Métodos (Parâmetros Primitivos vs. Referência, Retorno, `this`, Varargs)
- [x] 54 a 56: Encapsulamento (Modificador `private`, Getters e Setters)
- [x] 57 a 59: Sobrecarga de Métodos e Construtores
- [x] 60 a 63: Blocos de Inicialização (Comuns e Estáticos) e Modificador `static`
- [x] 64 a 70: Associação de Objetos (1:1, 1:N, N:1, Bidirecional) e Leitura via Console
- [x] 71 a 75: Herança, `super`, Modificador `protected` e Sequência de Inicialização
- [x] 76 a 79: Sobrescrita de `toString` e Modificador `final` (Variáveis, Métodos e Classes)
- [x] 80 a 83: Enumerações (Atributos, Construtores, Métodos Abstratos e Busca)
- [x] 84 a 86: Classes e Métodos Abstratos
- [x] 87 a 89: Interfaces (Implementando Múltiplas, Atributos e Métodos Estáticos)
- [x] 90 a 94: Polimorfismo, Cast, `instanceof` e Programação Orientada a Interface

---

### Aula 39 a 43

- Classes, Objetos e Atributos

  - **Classe:** é um molde (*template*) que representa algo do mundo real, agrupando **atributos** (características) e **métodos** (comportamentos).
  - **Objeto e Referência:** um objeto é criado em memória com a palavra `new` e acessado por uma variável de referência (imprimir a variável direto exibe o endereço de memória).
  - **Valores padrão:** atributos de classe recebem valores padrão automaticamente (`0`, `0.0`, `'\u0000'`, `false`, `null`). Atribuir um valor fixo direto na classe (ex.: `public String nome = "Zoro";`) faz com que todos os novos objetos já nasçam com esse valor.

```java
// Classe de domínio (pacote dominio)
public class Estudante {
    public String nome;
    public int idade;
    public char sexo;
}

// Instanciação e acesso (pacote test)
// Tipo variavelReferencia = new Tipo();
Estudante estudante = new Estudante();
estudante.nome = "Luffy";
estudante.idade = 21;
estudante.sexo = 'M';
```

- Coesão

  - Mede o quão específico é o propósito de uma classe — **alta coesão** significa que cada classe tem uma única responsabilidade bem definida.
  - Na prática, não se deve misturar domínios diferentes na mesma classe (ex.: atributos de `Professor` dentro de `Aluno`) nem colocar o método `main` dentro de classes de domínio (separa-se em pacotes `dominio` e `test`).

```java
// Alta coesão: cada domínio em sua própria classe
public class Professor {
    public String nome;
    public int idade;
    public char sexo;
}
```

- Referência de Objetos

  - Variáveis de referência do mesmo tipo podem ser reatribuídas para apontar para o **mesmo objeto em memória** (`carro1 = carro2;`).
  - Quando um objeto perde todas as suas referências, aquele espaço em memória não pode mais ser recuperado e será descartado pelo *Garbage Collector*.

```java
public class Carro {
    public String nome;
    public String modelo;
    public int ano;
}

// Uso e troca de referência (pacote test)
Carro carro1 = new Carro();
carro1.nome = "Fusca Bala";
carro1.modelo = "Sport";
carro1.ano = 1969;

Carro carro2 = new Carro();
carro2.nome = "Mustang";
carro2.modelo = "GT 500";
carro2.ano = 1968;

// carro1 passa a apontar para o mesmo objeto de carro2 (o objeto "Fusca Bala" é perdido)
carro1 = carro2;
```

---

### Aula 44 a 53

- Métodos (`void`) e Parâmetros

  - Métodos definem os **comportamentos** de uma classe (seguem a convenção *camelCase*, como variáveis).
  - `void` indica que o método **não retorna nada** para quem o chamou (pode ter *saída* no console, mas não *retorno*).
  - **Parâmetros** são variáveis locais declaradas na assinatura do método; cada parâmetro precisa declarar explicitamente o seu tipo (`int num1, int num2`).

```java
// modificador tipoRetorno nomeMetodo(Tipo param1, Tipo param2) { ... }
public class Calculadora {
    public void somaDoisNumeros() {
        System.out.println(10 + 10);
    }

    public void multiplicaDoisNumeros(int num1, int num2) {
        System.out.println(num1 * num2);
    }
}
```

- Retorno (`return`)

  - Quando o método não é `void`, ele devolve um valor compatível com o tipo declarado na assinatura, podendo ser guardado em uma variável ou impresso diretamente (não é possível passar um método `void` dentro de `System.out.println()`).
  - Em métodos `void`, o `return;` sozinho pode ser usado para encerrar a execução do método imediatamente (como um `break`).

```java
public double divideDoisNumeros(double num1, double num2) {
    if (num2 == 0) {
        return 0; // encerra o método e retorna 0
    }
    return num1 / num2;
}

public void imprimeDivisao(double num1, double num2) {
    if (num2 == 0) {
        System.out.println("Não existe divisão por zero");
        return; // interrompe a execução em método void
    }
    System.out.println(num1 / num2);
}
```

- Passagem de Parâmetros: Primitivos vs. Referência

  - **Tipo primitivo:** o Java envia uma **cópia** do valor; alterar o parâmetro dentro do método não modifica a variável original.
  - **Tipo referência (objetos):** o Java envia uma cópia da **referência** (endereço de memória); alterar atributos do objeto dentro do método modifica o objeto original para todas as variáveis que apontam para ele.

```java
// Primitivo: num1 e num2 originais não são alterados
public void alteraDoisNumeros(int num1, int num2) {
    num1 = 99;
    num2 = 33;
}

// Referência: altera o estado do objeto original em memória
public void imprime(Estudante estudante) {
    System.out.println(estudante.nome);
    estudante.nome = "Gohan"; // afeta o objeto fora do método
}
```

- Referência `this`

  - Palavra reservada usada dentro da própria classe para referenciar os atributos e métodos do **objeto atual** que está executando a chamada, dispensando passar o objeto por parâmetro.

```java
public class Estudante {
    public String nome;
    public int idade;
    public char sexo;

    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println(this.sexo);
    }
}
```

- `Varargs`

  - Forma simplificada de receber um array como parâmetro (`Tipo... nome`), permitindo passar um array pronto ou vários valores separados por vírgula.
  - **Regra:** se o método possuir outros parâmetros, o *varargs* deve ser obrigatoriamente o **último**.

```java
// modificador retorno nome(Tipo... variavel)
public void somaVarArgs(int... numeros) {
    int soma = 0;
    for (int num : numeros) {
        soma += num;
    }
    System.out.println(soma);
}

// Chamadas válidas:
calculadora.somaVarArgs(1, 2, 3, 4, 5);
calculadora.somaVarArgs(new int[]{1, 2, 3});
```

- Exercício (`Funcionario`) e Verificação de `null`

  - Ao trabalhar com atributos do tipo referência (como arrays) dentro de métodos, é boa prática validar se o valor é `null` antes de iterar para evitar `NullPointerException`.

```java
public class Funcionario {
    public String nome;
    public int idade;
    public double[] salarios;

    public void imprimeMediaSalario() {
        if (salarios == null) {
            return;
        }
        double media = 0;
        for (double salario : salarios) {
            media += salario;
        }
        media /= salarios.length;
        System.out.println("Média salarial: " + media);
    }
}
```

---

### Aula 54 a 56

- Acoplamento e Modificador `private`

  - **Acoplamento:** mede o quanto uma classe conhece e depende de outra (quanto menor, melhor). Deixar atributos `public` aumenta o acoplamento e impede proteger regras de negócio (como bloquear uma idade negativa).
  - **`private`:** restringe o acesso aos atributos ou métodos apenas para dentro da própria classe/objeto. Fora do objeto, a variável de referência consegue acessar apenas o que for `public`.

```java
public class Pessoa {
    private String nome;
    private int idade;

    public void imprime() {
        // Dentro da própria classe é possível acessar atributos privados ou usar os getters
        System.out.println(this.nome);
        System.out.println(this.idade);
    }
}
```

- Getters e Setters (`get` e `set`)

  - Convenção padrão do Java para expor acesso controlado a atributos privados (amplamente utilizada por frameworks).
  - **`set` (Setter):** método `public void` usado para atribuir valores e aplicar validações. Quando o parâmetro tem o mesmo nome do atributo, o uso de `this` é obrigatório para diferenciar o atributo do objeto da variável local.
  - **`get` (Getter):** método `public` com o mesmo tipo de retorno do atributo, sem parâmetros, usado para ler o valor em memória.
  - **Atalho no IntelliJ:** `Alt + Insert` gera automaticamente Getters e Setters.

```java
// Setter (atribuição com validação)
public void setIdade(int idade) {
    if (idade < 0) {
        System.out.println("Idade inválida");
        return;
    }
    this.idade = idade;
}

public void setNome(String nome) {
    this.nome = nome;
}

// Getter (leitura)
public String getNome() {
    return this.nome;
}

public int getIdade() {
    return this.idade;
}
```

- Controle de Escrita (Atributos Somente Leitura)

  - Nem todo atributo privado precisa ter `get` e `set`. Para proteger valores calculados internamente pela própria classe (como `media` em `Funcionario`), mantém-se apenas o `get` e **remove-se o `set`**, bloqueando alterações externas.

```java
public class Funcionario {
    private String nome;
    private int idade;
    private double[] salarios;
    private double media; // apenas leitura: sem setMedia()

    public void imprimeMediaSalario() {
        if (salarios == null) {
            return;
        }
        for (double salario : salarios) {
            media += salario;
        }
        media /= salarios.length;
        System.out.println("Média salarial: " + media);
    }

    public double getMedia() {
        return media;
    }
}
```

---

### Aula 57 a 59

- Sobrecarga de Métodos

  - Consiste em criar métodos com o **exato mesmo nome**, alterando apenas a **quantidade ou o tipo dos parâmetros** (modificador de acesso e tipo de retorno não importam para a sobrecarga).
  - Permite evoluir uma classe adicionando novos parâmetros sem quebrar chamadas antigas já existentes no código.
  - Para evitar código duplicado, o método sobrecarregado pode delegar a inicialização chamando a versão anterior (`this.init(...)`).

```java
public class Anime {
    private String nome;
    private String tipo;
    private int episodios;
    private String genero;

    public void init(String nome, String tipo, int episodios) {
        this.nome = nome;
        this.tipo = tipo;
        this.episodios = episodios;
    }

    // Sobrecarga: mesmo nome, quantidade de parâmetros diferente
    public void init(String nome, String tipo, int episodios, String genero) {
        this.init(nome, tipo, episodios); // evita repetição de código
        this.genero = genero;
    }
}
```

- Construtores

  - Responsáveis por dar origem ao objeto no momento do `new`, sendo executados **antes de qualquer método** e permitindo exigir dados obrigatórios na criação.
  - **Sintaxe:** modificador de acesso + **exato nome da classe**, **sem nenhum tipo de retorno** (colocar `void` ou qualquer tipo transforma o construtor em um método comum).
  - **Construtor padrão:** se nenhum construtor for declarado, o compilador gera automaticamente um construtor sem argumentos no arquivo `.class`. Ao definir qualquer construtor manualmente, o padrão deixa de ser criado.

```java
// modificador NomeDaClasse(parametros) { ... }
public class Anime {
    private String nome;
    private String tipo;
    private int episodios;
    private String genero;

    public Anime(String nome, String tipo, int episodios, String genero) {
        this.nome = nome;
        this.tipo = tipo;
        this.episodios = episodios;
        this.genero = genero;
    }
}
```

- Sobrecarga de Construtores e `this(...)`

  - Assim como métodos, uma classe pode ter múltiplos construtores com diferentes assinaturas de parâmetros (ex.: permitir criar o objeto vazio ou com dados adicionais sem quebrar o código existente).
  - Para chamar um construtor dentro de outro, utiliza-se a sintaxe especial `this(...)`.
  - **Regras do `this(...)`:** só pode ser chamado dentro de um construtor e deve ser obrigatoriamente a **primeira linha executável** dele.

```java
public class Anime {
    private String nome;
    private String tipo;
    private int episodios;
    private String genero;
    private String estudio;

    public Anime() {
        System.out.println("Dentro do construtor sem argumentos");
    }

    public Anime(String nome, String tipo, int episodios, String genero) {
        this(); // chama o construtor sem argumentos (precisa ser a 1ª linha)
        this.nome = nome;
        this.tipo = tipo;
        this.episodios = episodios;
        this.genero = genero;
    }

    public Anime(String nome, String tipo, int episodios, String genero, String estudio) {
        this(nome, tipo, episodios, genero); // chama o construtor de 4 parâmetros
        this.estudio = estudio;
    }
}
```

---

### Aula 60 a 63

- Bloco de Inicialização de Instância (`{ ... }`)

  - Bloco executado **todas as vezes** que uma instância (objeto) é criada, sempre **antes do construtor**.
  - Pode ser declarado em qualquer lugar da classe (por convenção, antes dos construtores) e evita duplicar código de inicialização quando há múltiplos construtores.

```java
public class Anime {
    private String nome;
    private int[] episodios;

    // Bloco de inicialização de instância
    {
        episodios = new int[100];
        for (int i = 0; i < episodios.length; i++) {
            episodios[i] = i + 1;
        }
    }

    public Anime(String nome) {
        this.nome = nome;
    }

    public Anime() {
        for (int episodio : this.episodios) {
            System.out.print(episodio + " ");
        }
    }
}
```

- Modificador `static` (Atributos)

  - Faz o atributo pertencer à **classe** e não a um objeto específico; todas as instâncias compartilham o mesmo valor (alterá-lo afeta todos os objetos).
  - Deve ser acessado pelo **nome da classe** (`Carro.velocidadeLimite`), funcionando mesmo sem nenhum objeto instanciado em memória.

```java
public class Carro {
    private String nome;
    private double velocidadeMaxima;
    public static double velocidadeLimite = 250; // pertence à classe Carro
}

// Acesso pelo nome da classe (afeta todas as instâncias)
Carro.velocidadeLimite = 180;
```

- Métodos `static`

  - Convenção: modificador de acesso antes do `static` (`public static`).
  - **Restrição:** métodos estáticos **não possuem `this`** e **não podem acessar atributos ou métodos de instância** (não estáticos), pois podem ser chamados sem existir um objeto em memória. O contrário é permitido (métodos de instância acessam membros estáticos).
  - **Boa prática:** usar `static` quando o método não acessa nenhum atributo da instância (ex.: métodos utilitários).

```java
public class Carro {
    private static double velocidadeLimite = 250;

    public static void setVelocidadeLimite(double velocidadeLimite) {
        // Usa o nome da classe em vez de "this" para referenciar o atributo estático
        Carro.velocidadeLimite = velocidadeLimite;
    }

    public static double getVelocidadeLimite() {
        return Carro.velocidadeLimite;
    }
}

// Chamada sem precisar instanciar Carro
Carro.setVelocidadeLimite(180);
```

- Bloco de Inicialização Estático (`static { ... }`) e Ordem de Execução

  - Executado **apenas uma vez**, quando a JVM carrega a classe (antes mesmo de alocar memória para qualquer objeto). Havendo mais de um bloco, executam na ordem em que aparecem no código.
  - Assim como métodos estáticos, não pode acessar atributos de instância.
  - **Ordem completa de inicialização:**
    0. Bloco de inicialização `static` é executado quando a JVM carrega a classe (1x).
    1. Alocado espaço em memória para o objeto.
    2. Cada atributo de classe é criado e inicializado com valores padrão ou o que for passado.
    3. Bloco de inicialização de instância é executado (a cada novo objeto).
    4. Construtor é executado.

```java
public class Anime {
    private String nome;
    private static int[] episodios;

    // Executado apenas 1 vez ao carregar a classe
    static {
        System.out.println("Dentro do bloco de inicialização estático");
        episodios = new int[100];
        for (int i = 0; i < episodios.length; i++) {
            episodios[i] = i + 1;
        }
    }

    // Executado toda vez que um objeto Anime for criado
    {
        System.out.println("Dentro do bloco de inicialização não estático");
    }
}
```

---

### Aula 64 a 70

- Arrays com Objetos

  - Um array de objetos armazena **referências** para instâncias em memória (não os objetos em si).
  - Pode ser percorrido normalmente com `for` ou `foreach` para invocar métodos de cada objeto.

```java
Jogador jogador1 = new Jogador("Pelé");
Jogador jogador2 = new Jogador("Romário");
Jogador jogador3 = new Jogador("Cafu");

Jogador[] jogadores = {jogador1, jogador2, jogador3};

for (Jogador jogador : jogadores) {
    jogador.imprime();
}
```

- Associação Unidirecional (`1:1`, `N:1` e `1:N`)

  - **Associação** é o relacionamento entre classes/objetos. Na forma **unidirecional**, apenas um dos lados conhece (possui referência para) o outro.
  - **`1:1` (Um para Um):** um objeto referencia apenas um outro objeto (ex.: `Seminario` possui um `Local`).
  - **`N:1` (Muitos para Um):** vários objetos apontam para um único objeto (ex.: vários `Jogador`es pertencem a um `Time`, mas `Time` não referencia `Jogador`).
  - **`1:N` (Um para Muitos):** um objeto guarda um array de referências de outro (ex.: uma `Escola` possui vários `Professor`es, mas `Professor` não referencia `Escola`).
  - **Boa prática:** sempre validar `!= null` antes de acessar atributos ou iterar sobre arrays associados para evitar `NullPointerException`.

```java
// N:1 unidirecional (Jogador -> Time)
public class Jogador {
    private String nome;
    private Time time;

    public void imprime() {
        System.out.println(this.nome);
        if (time != null) {
            System.out.println(time.getNome());
        }
    }
}

// 1:N unidirecional (Escola -> Professor[])
public class Escola {
    private String nome;
    private Professor[] professores;

    public void imprime() {
        System.out.println(this.nome);
        if (professores == null) return;
        for (Professor professor : professores) {
            System.out.println(professor.getNome());
        }
    }
}
```

- Associação Bidirecional

  - Os **dois lados** possuem referência um para o outro (ex.: `Jogador` tem `Time` e `Time` tem `Jogador[]`; `Aluno` tem `Seminario` e `Seminario` tem `Aluno[]`).
  - Exige atenção para manter os dois lados sincronizados e consistentes ao associar os objetos.

```java
// Time também passa a referenciar seus jogadores
public class Time {
    private String nome;
    private Jogador[] jogadores;

    public void imprime() {
        System.out.println(this.nome);
        if (jogadores == null) return;
        for (Jogador jogador : jogadores) {
            System.out.println(jogador.getNome());
        }
    }
}

// Na classe de teste (associando os dois lados)
jogador.setTime(time);
time.setJogadores(jogadores);
```

- Leitura de Dados via Console (`Scanner`)

  - A classe `java.util.Scanner` permite capturar entradas do teclado passando `System.in

### Aula 71 a 75

- Herança (`extends`)

  - Permite que uma classe (**subclasse**, mais especializada) herde todos os atributos e métodos de outra (**superclasse**, mais genérica) mantendo uma relação **"é um"** (ex.: `Funcionario` é uma `Pessoa`).
  - Em Java **não existe herança múltipla** de classes (uma classe só pode estender uma única superclasse).
  - **Cuidado:** herança cria **forte acoplamento** (alterações na superclasse afetam todas as subclasses); use apenas quando precisar estender funcionalidades ou aplicar polimorfismo.

```java
// Superclasse (mais genérica)
public class Pessoa {
    protected String nome;
    protected String cpf;
    protected Endereco endereco;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.cpf);
        System.out.println(this.endereco.getRua() + " " + this.endereco.getCep());
    }
}

// Subclasse (mais especializada)
public class Funcionario extends Pessoa {
    private double salario;

    public Funcionario(String nome) {
        super(nome); // obrigatoriamente na 1ª linha se a superclasse não tiver construtor padrão
    }
}
```

- Sobrescrita e Palavra `super` (Métodos e Construtores)

  - **Sobrescrita:** reescrever um método na subclasse com a **mesma assinatura** da superclasse para especializar seu comportamento.
  - **`super.metodo()`:** referencia a superclasse para reaproveitar o comportamento original antes ou depois de adicionar a lógica da subclasse.
  - **`super(...)` em construtores:** se a superclasse declara construtores com parâmetros (sem construtor padrão), todas as subclasses são obrigadas a chamar `super(...)` como **primeira linha** de seus construtores (não pode ser usado junto com `this(...)` no mesmo construtor).

```java
public class Funcionario extends Pessoa {
    private double salario;

    public Funcionario(String nome) {
        super(nome); // chama o construtor da superclasse Pessoa
    }

    @Override
    public void imprime() {
        super.imprime(); // executa o imprime() de Pessoa
        System.out.println(this.salario);
    }
}
```

- Modificador `protected`

  - Concede acesso direto aos atributos ou métodos para **todas as subclasses** (em qualquer pacote) **e** para **todas as classes que estiverem no mesmo pacote**.

```java
// Dentro de Funcionario (subclasse de Pessoa, mesmo em outro pacote)
public void relatorioPagamento() {
    // Acesso direto a this.nome porque o atributo é protected em Pessoa
    System.out.println("Eu " + this.nome + " recebi o salário de " + this.salario);
}
```

- Sequência de Inicialização na Herança

  - Ao instanciar uma subclasse, a JVM carrega primeiro os blocos estáticos (pai → filho) e depois aloca e inicializa toda a estrutura da superclasse antes de inicializar a subclasse:
    0. Bloco de inicialização `static` da **superclasse** (ao carregar a classe pai).
    1. Bloco de inicialização `static` da **subclasse** (ao carregar a classe filha).
    2. Alocado espaço em memória para o objeto da **superclasse**.
    3. Atributos da **superclasse** criados e inicializados com valores padrão ou definidos.
    4. Blocos de inicialização de instância da **superclasse** executados na ordem em que aparecem.
    5. Construtor da **superclasse** executado.
    6. Alocado espaço em memória para o objeto da **subclasse**.
    7. Atributos da **subclasse** criados e inicializados com valores padrão ou definidos.
    8. Blocos de inicialização de instância da **subclasse** executados na ordem em que aparecem.
    9. Construtor da **subclasse** executado.

```java
// Saída ao executar: new Funcionario("Jiraya");
// 1º: Blocos static de Pessoa -> Blocos static de Funcionario
// 2º: Blocos de instância de Pessoa -> Construtor de Pessoa
// 3º: Blocos de instância de Funcionario -> Construtor de Funcionario
```

---

### Aula 76 a 79

- Sobrescrita do Método `toString` (`Object`)

  - Toda classe em Java herda implicitamente de `java.lang.Object`. Imprimir uma variável de referência no console (`System.out.println(anime)`) chama automaticamente o método `toString()`, que por padrão exibe `pacote.Classe@hash`.
  - **Sobrescrita (`@Override`):** permite personalizar a representação textual do objeto. A anotação `@Override` garante em tempo de compilação que a assinatura realmente corresponde a um método da superclasse (mesmo nome, mesmos parâmetros, retorno compatível e modificador de acesso igual ou menos restritivo).
  - **Atalho no IntelliJ:** `Alt + Insert` → `toString()`.

```java
public class Anime {
    private String nome;

    public Anime(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Anime{" +
                "nome='" + nome + '\'' +
                '}';
    }
}

// Uso:
Anime anime = new Anime("Dr. Stone");
System.out.println(anime); // Chama anime.toString() automaticamente
```

- Modificador `final` em Variáveis Primitivas (Constantes)

  - Define uma **constante** cujo valor não pode ser alterado após ser inicializado (precisa ser atribuído na declaração, em um bloco de inicialização ou no construtor).
  - **Convenção de nomenclatura:** letras maiúsculas separadas por underline (`UPPER_SNAKE_CASE`), geralmente acompanhado de `static`.

```java
public class Carro {
    private String nome;
    public static final double VELOCIDADE_LIMITE = 250; // constante da classe
}
```

- Modificador `final` em Variáveis de Referência

  - Impede que a variável passe a apontar para **outro objeto** em memória (`carro.COMPRADOR = new Comprador()` gera erro de compilação).
  - Os **atributos internos** do objeto referenciado continuam podendo ser alterados normalmente.

```java
public class Carro {
    private String nome;
    public final Comprador COMPRADOR = new Comprador();
}

// Na classe de teste:
Carro carro = new Carro();
// carro.COMPRADOR = new Comprador(); // ERRO: referência final não pode ser trocada
carro.COMPRADOR.setNome("Kuririn");   // PERMITIDO: altera os dados internos do objeto
```

- Modificador `final` em Classes e Métodos

  - **Classe `final`:** proíbe que a classe seja estendida por herança (ex.: a classe `String` do Java é `final` para garantir seu comportamento imutável). Não pode ser combinada com `abstract`.
  - **Método `final`:** pode ser herdado normalmente, mas **não pode ser sobrescrito** nas subclasses.

```java
// Classe que NÃO pode ser estendida (extends)
public final class Ferrari extends Carro {
}

// Método que pode ser herdado, mas NÃO pode ser sobrescrito
public class Carro {
    private String nome;

    public final void imprime() {
        System.out.println(this.nome);
    }
}
```

---

### Aula 80 a 83

- Enumerações (`enum`) — Introdução

  - Tipo especial de classe usado para representar um conjunto fixo e limitado de valores constantes (ex.: `PESSOA_FISICA`, `PESSOA_JURIDICA`).
  - Todos os elementos declarados são implicitamente constantes (`public static final`) do próprio tipo da enumeração, garantindo **segurança de tipagem** (*type safety*) ao impedir valores inválidos.
  - Por padrão, o `toString()` imprime o nome exato da constante. Também é possível declarar um `enum` dentro de outra classe, embora seja mais organizado mantê-lo em um arquivo separado.

```java
public enum TipoCliente {
    PESSOA_FISICA,
    PESSOA_JURIDICA
}

// Uso no atributo da classe Cliente:
Cliente cliente = new Cliente("Tsubasa", TipoCliente.PESSOA_FISICA);
```

- Atributos e Construtores

  - Enumerações podem possuir atributos (ex.: código numérico ou nome para relatório) e construtores para inicializá-los.
  - O construtor de um `enum` é sempre **`private`** (não pode ser chamado com `new` fora da própria enumeração).
  - Ao declarar atributos ou métodos, é obrigatório colocar ponto e vírgula (`;`) após a última constante.

```java
public enum TipoCliente {
    PESSOA_FISICA(1, "Pessoa Física"),
    PESSOA_JURIDICA(2, "Pessoa Jurídica");

    public final int VALOR;
    private String nomeRelatorio;

    TipoCliente(int valor, String nomeRelatorio) {
        this.VALOR = valor;
        this.nomeRelatorio = nomeRelatorio;
    }

    public String getNomeRelatorio() {
        return nomeRelatorio;
    }
}
```

- Sobrescrita de Métodos e Métodos Abstratos

  - Cada constante pode sobrescrever métodos individualmente para definir comportamentos específicos (eliminando cadeias de `if-else`).
  - Declarar o método como `abstract` dentro do `enum` torna obrigatório que todas as constantes forneçam sua própria implementação (o método abstrato não possui corpo).

```java
public enum TipoPagamento {
    DEBITO {
        @Override
        public double calcularDesconto(double valor) {
            return valor * 0.1;
        }
    },
    CREDITO {
        @Override
        public double calcularDesconto(double valor) {
            return valor * 0.05;
        }
    };

    public abstract double calcularDesconto(double valor);
}

// Uso:
System.out.println(TipoPagamento.DEBITO.calcularDesconto(100));  // 10.0
System.out.println(TipoPagamento.CREDITO.calcularDesconto(100)); // 5.0
```

- Busca por Nome (`valueOf`) e por Atributos (`values()`)

  - **`valueOf(String)`:** método nativo que retorna a enumeração correspondente ao **nome exato** da constante (lança `IllegalArgumentException` se não existir).
  - **Busca por atributo:** utiliza-se o método nativo `values()` (que retorna um array com todas as constantes do `enum`) dentro de um método `static` para localizar a constante pelo valor de um atributo customizado.

```java
// Dentro do enum TipoCliente:
public static TipoCliente tipoClientePorNomeRelatorio(String nomeRelatorio) {
    for (TipoCliente tipoCliente : values()) {
        if (tipoCliente.getNomeRelatorio().equals(nomeRelatorio)) {
            return tipoCliente;
        }
    }
    return null;
}

// Uso:
TipoCliente tc1 = TipoCliente.valueOf("PESSOA_FISICA");
TipoCliente tc2 = TipoCliente.tipoClientePorNomeRelatorio("Pessoa Física");
```

---

### Aula 84 a 86

- Classes Abstratas (`abstract class`)

  - Transforma a classe em um **molde (*template*)** criado exclusivamente para ser estendido por herança — ela **não pode ser instanciada** diretamente com `new`.
  - Classes que podem gerar objetos em memória são chamadas de **classes concretas** (ex.: `Gerente` e `Desenvolvedor` estendendo `Funcionario`).
  - Pode possuir atributos, métodos concretos e construtores (usados pelas subclasses via `super(...)`).
  - **Regra:** não é permitido combinar `final` e `abstract` na mesma classe (são opostos: `final` proíbe herança, `abstract` existe para ser estendida).

```java
public abstract class Funcionario {
    protected String nome;
    protected double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
        calculaBonus(); // executa a implementação da subclasse concreta
    }

    public abstract void calculaBonus();
}

// Subclasse concreta (pode ser instanciada com new)
public class Gerente extends Funcionario {
    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void calculaBonus() {
        this.salario += this.salario * 0.2;
    }
}
```

- Métodos Abstratos

  - Declarados com `abstract` e **sem corpo** (terminam em `;`), funcionando como um **contrato** que obriga toda subclasse concreta a implementar o método.
  - **Regra:** um método abstrato **só pode existir dentro de uma classe abstrata**; já uma classe abstrata pode conter métodos abstratos, métodos concretos ou ambos.

```java
public class Desenvolvedor extends Funcionario {
    public Desenvolvedor(String nome, double salario) {
        super(nome, salario);
    }

    // Obrigatório implementar o método abstrato herdado
    @Override
    public void calculaBonus() {
        this.salario += this.salario * 0.05;
    }
}
```

- Regras de Herança entre Classes Abstratas

  - Quando uma **classe abstrata estende outra classe abstrata** (ex.: `Funcionario extends Pessoa`), ela **não é obrigada** a implementar os métodos abstratos da superclasse; a obrigação recai sobre as primeiras subclasses concretas.
  - Caso a classe abstrata intermediária forneça uma implementação para o método abstrato herdado, suas subclasses concretas herdam essa implementação pronta e deixam de ser obrigadas a sobrescrevê-lo (podendo fazê-lo apenas se quiserem).

```java
public abstract class Pessoa {
    public abstract void imprime();
}

public abstract class Funcionario extends Pessoa {
    protected String nome;
    protected double salario;

    // Implementar imprime() aqui desobriga Gerente e Desenvolvedor de sobrescrevê-lo
    @Override
    public void imprime() {
        System.out.println("Imprimindo...");
    }

    public abstract void calculaBonus();
}
```

---

### Aula 87 a 89

- Interfaces (`interface` e `implements`)

  - Funciona como um **contrato** que define o que uma classe deve fazer. Assim como classes abstratas, **não pode ser instanciada** diretamente com `new` (mas pode ser usada como tipo da variável de referência) e **não pode ser `final`**.
  - Por padrão, todos os métodos sem implementação em uma interface são implicitamente **`public abstract`** (não é obrigatório escrever os modificadores).
  - Classes utilizam `implements` (em vez de `extends`) para cumprir o contrato da interface.

```java
public interface DataLoader {
    void load(); // implicitamente public abstract
}

public class DatabaseLoader implements DataLoader {
    @Override
    public void load() {
        System.out.println("Carregando dados do banco de dados");
    }
}
```

- Implementando Múltiplas Interfaces e Métodos `default` (Java 8+)

  - **Múltiplas interfaces:** diferente da herança de classes (que permite estender apenas uma superclasse), uma mesma classe pode implementar **várias interfaces** separadas por vírgula.
  - **Métodos `default`:** introduzidos no Java 8 para permitir evoluir interfaces sem quebrar código antigo (retrocompatibilidade). Possuem implementação na própria interface (continuam implicitamente `public`) e **não obrigam** as classes implementadoras a sobrescrevê-los.

```java
public interface DataRemover {
    void remove();
}

public interface DataLoader {
    void load();

    // Método concreto (Java 8+): implementação opcional nas classes
    default void checkPermission() {
        System.out.println("Fazendo checagem de permissões");
    }
}

public class DatabaseLoader implements DataLoader, DataRemover {
    @Override
    public void load() {
        System.out.println("Carregando dados do banco de dados");
    }

    @Override
    public void remove() {
        System.out.println("Removendo dados do banco de dados");
    }

    @Override
    public void checkPermission() {
        System.out.println("Checando permissões no banco de dados");
    }
}
```

- Modificadores de Acesso na Sobrescrita

  - Ordem do mais restritivo para o mais liberal: `private` → `default` (pacote) → `protected` → `public`.
  - Ao sobrescrever um método, **nunca** é permitido usar um modificador mais restritivo. Como todos os métodos de uma interface são `public`, eles devem obrigatoriamente ser implementados como **`public`** nas classes.

- Atributos e Métodos Estáticos em Interfaces

  - **Atributos:** todos os atributos declarados em uma interface são implicitamente constantes (**`public static final`**).
  - **Métodos `static`:** pertencem à interface e **nunca são sobrescritos** pelas classes que a implementam. Mesmo que uma classe declare um método estático com a mesma assinatura, os dois são independentes e chamados pelos seus respectivos nomes.

```java
public interface DataLoader {
    int MAX_DATA_SIZE = 10; // implicitamente public static final

    void load();

    static void retrieveMaxDataSize() {
        System.out.println("Dentro do retrieveMaxDataSize na interface");
    }
}

public class DatabaseLoader implements DataLoader {
    @Override
    public void load() {
        System.out.println("Carregando dados do banco de dados");
    }

    // Não sobrescreve o método da interface (é um método estático independente)
    public static void retrieveMaxDataSize() {
        System.out.println("Dentro do retrieveMaxDataSize na classe DatabaseLoader");
    }
}

// Uso:
DataLoader.retrieveMaxDataSize();
DatabaseLoader.retrieveMaxDataSize();
```

---

### Aula 90 a 94

- Polimorfismo — Conceito e Funcionamento

  - **Polimorfismo** ("múltiplas formas") permite que uma **variável de referência de um tipo mais genérico** (superclasse ou interface) aponte para um **objeto de um tipo mais específico** (subclasse ou classe implementadora).
  - **Regra de compilação vs. execução:** quem define **quais métodos e atributos podem ser chamados** é o tipo da **variável de referência** (como um controle remoto mais simples); quem **executa** o comportamento sobrescrito em tempo de execução é o **objeto real** em memória.
  - Por isso, uma referência do tipo `Produto` apontando para `new Tomate(...)` consegue executar o `calcularImposto()` de `Tomate`, mas **não enxerga** métodos exclusivos de `Tomate` (como `getDataValidade()`).

```java
public interface Taxavel {
    double calcularImposto();
}

public abstract class Produto implements Taxavel {
    protected String nome;
    protected double valor;

    public Produto(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getNome() { return nome; }
    public double getValor() { return valor; }
}

public class Computador extends Produto {
    public static final double IMPOSTO_POR_CENTO = 0.21;

    public Computador(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        return this.valor * IMPOSTO_POR_CENTO;
    }
}

public class Tomate extends Produto {
    public static final double IMPOSTO_POR_CENTO = 0.06;
    private String dataValidade;

    public Tomate(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        return this.valor * IMPOSTO_POR_CENTO;
    }

    public String getDataValidade() { return dataValidade; }
    public void setDataValidade(String dataValidade) { this.dataValidade = dataValidade; }
}

// Referência genérica (Produto) apontando para objetos específicos
Produto produto1 = new Computador("Ryzen 9", 3000);
Produto produto2 = new Tomate("Tomate Americano", 20);
```

- Parâmetros Polimórficos

  - Receber o tipo mais genérico (`Produto`) como parâmetro de um método evita duplicar métodos para cada subclasse (`calcularImpostoComputador`, `calcularImpostoTomate`) e facilita a manutenção ao adicionar novos produtos (ex.: `Televisao`).

```java
public class CalculadoraImposto {
    // Aceita qualquer subclasse de Produto (Computador, Tomate, Televisao...)
    public static void calcularImposto(Produto produto) {
        System.out.println("Relatório de imposto");
        double imposto = produto.calcularImposto();
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço: " + produto.getValor());
        System.out.println("Imposto a ser pago: " + imposto);
    }
}
```

- Cast de Objetos e Operador `instanceof`

  - **Widening Cast (Upcasting):** conversão implícita de subclasse para superclasse (`Produto p = new Tomate(...);`). Sempre seguro.
  - **Narrowing Cast (Downcasting):** conversão explícita de superclasse para subclasse (`Tomate t = (Tomate) produto;`) para acessar membros exclusivos da subclasse. Se o objeto real em memória não for do tipo informado, lança **`ClassCastException`** em tempo de execução.
  - **`instanceof`:** verifica em tempo de execução se o objeto apontado pela referência é uma instância de determinada classe antes de realizar o cast com segurança.

```java
public static void calcularImposto(Produto produto) {
    double imposto = produto.calcularImposto();
    System.out.println("Produto: " + produto.getNome() + " | Imposto: " + imposto);

    // Verifica o tipo real em memória antes do downcasting
    if (produto instanceof Tomate) {
        Tomate tomate = (Tomate) produto;
        System.out.println("Data de validade: " + tomate.getDataValidade());
    }

    // Java 16+ (Pattern Matching for instanceof): verifica e já faz o cast na mesma linha
    // if (produto instanceof Tomate tomate) {
    //     System.out.println(tomate.getDataValidade());
    // }
}
```

- Programação Orientada a Interface

  - Declarar a variável de referência pelo tipo da **interface** em vez da classe concreta reduz o acoplamento: para trocar o comportamento (ex.: salvar em banco de dados, arquivo ou memória), basta alterar apenas a classe instanciada após o `new`, sem modificar o restante do código.
  - É o mesmo princípio usado no próprio Java, como em coleções (`List<String> list = new ArrayList<>();` podendo trocar facilmente para `new LinkedList<>();`).

```java
public interface Repositorio {
    void salvar();
}

public class RepositorioBancoDeDados implements Repositorio {
    @Override
    public void salvar() {
        System.out.println("Salvando em um banco de dados");
    }
}

public class RepositorioMemoria implements Repositorio {
    @Override
    public void salvar() {
        System.out.println("Salvando em memória");
    }
}

// Uso orientado a interface: só muda a implementação no "new"
Repositorio repositorio = new RepositorioBancoDeDados();
repositorio.salvar();
```

---