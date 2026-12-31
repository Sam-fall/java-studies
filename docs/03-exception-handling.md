### 03. Tratamento de Exceções
- [x] 95 a 97: Hierarquia de Exceções (`Throwable`, `Error`, `Exception`, `RuntimeException`)
- [x] 98 a 99: Lançando Exceções Unchecked e Checked
- [ ] 100 a 102: Bloco `finally`, Múltiplos `catch` e Multi-catch em Linha
- [ ] 103: `try-with-resources` (`AutoCloseable`)
- [ ] 104: Criação de Exceções Customizadas
- [ ] 105: Regras de Exceção na Sobrescrita de Métodos

### Aula 95 a 99

- Hierarquia de Exceções (`Throwable`, `Error`, `Exception` e `RuntimeException`)

  - Em Java, todos os erros e exceções são objetos que herdam da superclasse **`Throwable`**, dividida em dois grandes ramos: **`Error`** e **`Exception`**.
  - **`Error`:** situações críticas da JVM das quais o programa geralmente não consegue se recuperar em tempo de execução (ex.: `OutOfMemoryError` e `StackOverflowError`). Normalmente exigem parar a aplicação, corrigir a causa e reiniciar.
  - **`Exception` (Checked / Verificadas):** filhas diretas de `Exception` (que não herdam de `RuntimeException`). Representam falhas muitas vezes fora do controle direto do código (ex.: `IOException` ao manipular arquivos). O **compilador obriga** a tratá-las com `try/catch` ou declará-las na assinatura com `throws`.
  - **`RuntimeException` (Unchecked / Não verificadas):** filhas de `RuntimeException`. Na maioria dos casos indicam erro de lógica ou falta de validação do desenvolvedor (ex.: `NullPointerException`, `ArrayIndexOutOfBoundsException`, `IllegalArgumentException`, `ArithmeticException`). O compilador **não obriga** o tratamento.

```text
java.lang.Throwable
├── Error                      (falhas graves da JVM: StackOverflowError, OutOfMemoryError)
└── Exception                  (checked — compilador obriga tratar ou declarar throws)
    ├── IOException
    ├── SQLException
    └── RuntimeException       (unchecked — geralmente erro de programação)
        ├── NullPointerException
        ├── IllegalArgumentException
        ├── ArithmeticException
        └── ArrayIndexOutOfBoundsException
```

- Lançando Exceções *Unchecked* (`throw`)

  - Use **`throw new`** para interromper o fluxo e lançar uma exceção quando um argumento ou estado inválido for passado (ex.: validar divisão por zero antes de calcular).
  - Como `RuntimeException` e suas subclasses (como `IllegalArgumentException`) são *unchecked*, declarar `throws` na assinatura do método é opcional.

```java
public static int divisao(int a, int b) {
    if (b == 0) {
        throw new IllegalArgumentException("Argumento ilegal, não pode ser zero.");
    }
    return a / b;
}

public static void main(String[] args) {
    try {
        divisao(1, 0);
    } catch (RuntimeException e) {
        e.printStackTrace();
    }
    System.out.println("Código finalizado");
}
```

- Tratando e Lançando Exceções *Checked* (`try/catch`, `throws` e Relançamento)

  - **`try / catch`:** o próprio método captura e resolve a exceção localmente.
    - Prefira capturar exceções **específicas** (ex.: `IOException`) em vez da genérica `Exception`, para oferecer um tratamento adequado.
    - **Boa prática:** evite colocar regras de negócio dentro do bloco `catch`; use-o apenas para lidar com a falha (log, mensagem, relançamento).
  - **`throws` na assinatura:** transfere a responsabilidade de tratamento para quem chamar o método (ideal para métodos públicos/reutilizáveis).
  - **Abordagem híbrida (relançamento):** captura a exceção para registrar o erro (ex.: `printStackTrace()`) e a relança com `throw e;` para que quem chamou também decida como reagir.

```java
// Opção 1: O próprio método trata com try/catch (não precisa de throws)
private static void criarNovoArquivo() {
    File file = new File("arquivo\\test.txt");
    try {
        boolean isCriado = file.createNewFile();
        System.out.println("Arquivo criado: " + isCriado);
    } catch (IOException e) {
        e.printStackTrace();
    }
}

// Opção 2: Declara throws e delega o tratamento para quem chamar o método
public static void criarNovoArquivoDelegado() throws IOException {
    File file = new File("arquivo\\test.txt");
    boolean isCriado = file.createNewFile();
    System.out.println("Arquivo criado: " + isCriado);
}

// Opção 3 (Híbrida): Loga no catch e relança a exceção para quem chamou
public static void criarNovoArquivoRelancando() throws IOException {
    File file = new File("arquivo\\test.txt");
    try {
        boolean isCriado = file.createNewFile();
        System.out.println("Arquivo criado: " + isCriado);
    } catch (IOException e) {
        e.printStackTrace();
        throw e; // obriga o método a manter "throws IOException" na assinatura
    }
}
```

---