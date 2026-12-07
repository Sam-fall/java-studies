## Study Index
- [Course Progress](docs/progress.md)
- [01. Fundamentals and Syntax](docs/01-fundamentals-and-syntax.md)
- [02. Object-Oriented Programming (OOP)](docs/02-object-oriented-programming.md)
- [03. Exception Handling](docs/03-exception-handling.md)
- [04. Utility Classes and Strings](docs/04-utility-classes-and-strings.md)
- [05. I/O, NIO, and Serialization](docs/05-io-nio-and-serialization.md)
- [06. Collections and Generics](docs/06-collections-and-generics.md)
- [07. Functional Programming and Streams](docs/07-functional-programming-and-streams.md)
- [08. Concurrency and Threads](docs/08-concurrency-and-threads.md)
- [09. Design Patterns](docs/09-design-patterns.md)
- [10. Persistence with JDBC](docs/10-jdbc-persistence.md)
- [11. Unit Testing and JDK Features](docs/11-unit-testing-and-jdk-features.md)

#  Maratona Java DevDojo - Trilha de Revisão

Acompanhamento de estudos e consolidação das anotações da Maratona Java.

---

### 01. Fundamentos e Sintaxe
- [x] 00 a 09: Setup, Compilação Manual, IntelliJ, Pacotes e Comentários
- [ ] 10 a 14: Tipos Primitivos, Tamanho em Memória, Casting e Strings Básicas
- [ ] 15 a 19: Operadores Aritméticos, Relacionais, Lógicos (AND/OR) e Atribuição
- [ ] 20 a 26: Estruturas Condicionais (`if`, `else if`, Operador Ternário, `switch`)
- [ ] 27 a 31: Estruturas de Repetição (`while`, `do-while`, `for`, `break`, `continue`)
- [ ] 32 a 38: Arrays Unidimensionais, Multidimensionais, Inicialização e Foreach

### 02. Orientação a Objetos
- [ ] 39 a 43: Classes, Atributos, Coesão e Referência de Objetos
- [ ] 44 a 53: Métodos (Parâmetros Primitivos vs. Referência, Retorno, `this`, Varargs)
- [ ] 54 a 56: Encapsulamento (Modificador `private`, Getters e Setters)
- [ ] 57 a 59: Sobrecarga de Métodos e Construtores
- [ ] 60 a 63: Blocos de Inicialização (Comuns e Estáticos) e Modificador `static`
- [ ] 64 a 70: Associação de Objetos (1:1, 1:N, N:1, Bidirecional) e Leitura via Console
- [ ] 71 a 75: Herança, `super`, Modificador `protected` e Sequência de Inicialização
- [ ] 76 a 79: Sobrescrita de `toString` e Modificador `final` (Variáveis, Métodos e Classes)
- [ ] 80 a 83: Enumerações (Atributos, Construtores, Métodos Abstratos e Busca)
- [ ] 84 a 86: Classes e Métodos Abstratos
- [ ] 87 a 89: Interfaces (Implementando Múltiplas, Atributos e Métodos Estáticos)
- [ ] 90 a 94: Polimorfismo, Cast, `instanceof` e Programação Orientada a Interface

### 03. Tratamento de Exceções
- [ ] 95 a 97: Hierarquia de Exceções (`Throwable`, `Error`, `Exception`, `RuntimeException`)
- [ ] 98 a 99: Lançando Exceções Unchecked e Checked
- [ ] 100 a 102: Bloco `finally`, Múltiplos `catch` e Multi-catch em Linha
- [ ] 103: `try-with-resources` (`AutoCloseable`)
- [ ] 104: Criação de Exceções Customizadas
- [ ] 105: Regras de Exceção na Sobrescrita de Métodos

### 04. Classes Utilitárias e Manipulação de Dados
- [ ] 106 a 107: Wrappers, Autoboxing e Unboxing
- [ ] 108 a 111: `String`, String Pool, Performance e `StringBuilder`
- [ ] 112 a 114 / 118: Datas Legadas (`Date`, `Calendar`, `DateFormat`, `SimpleDateFormat`)
- [ ] 115 a 117 / 130: Internacionalização com `Locale` (Datas, Números, Moedas) e `ResourceBundle`
- [ ] 119 a 129: Nova API de Datas (`LocalDate`, `LocalTime`, `LocalDateTime`, `Instant`, `Duration`, `Period`, `ChronoUnit`, `TemporalAdjusters`, `ZonedDateTime`, `DateTimeFormatter`)
- [ ] 131 a 136: Expressões Regulares (`Pattern`, `Matcher`, Metacaracteres, Quantificadores, Âncoras)
- [ ] 137: `Scanner` com Tokens e Delimitadores

### 05. I/O, NIO.2 e Serialização
- [ ] 138 a 143: Java I/O (`File`, `FileWriter`, `FileReader`, `BufferedWriter`, `BufferedReader`)
- [ ] 144 a 148: Java NIO (`Path`, `Paths`, `Files`, Normalização, `resolve`, `relativize`)
- [ ] 149 a 152: Atributos de Arquivos (`BasicFileAttributes`, `DosFileAttribute`, `PosixFileAttributes`)
- [ ] 153 a 158: `DirectoryStream`, `SimpleFileVisitor`, `PathMatcher` e `ZipOutputStream`
- [ ] 159 a 160: Serialização (`Serializable`, palavra-chave `transient`)

### 06. Coleções e Generics
- [ ] 161 a 164: Contrato `equals` e `hashCode`
- [ ] 165: Complexidade Assintótica (Big-O aplicada a Coleções)
- [ ] 166 a 174: `List`, `ArrayList`, Ordenação, `Comparable`, `Comparator`, `binarySearch` e `Iterator`
- [ ] 175 a 177: `Set`, `HashSet`, `NavigableSet` e `TreeSet`
- [ ] 178 a 181: `Map`, `HashMap`, `LinkedHashMap`, `NavigableMap` e `TreeMap`
- [ ] 182: `Queue` e `PriorityQueue`
- [ ] 183 a 188: Generics (Wildcards `? extends`, `? super`, Classes e Métodos Genéricos)

### 07. Programação Funcional e Streams
- [ ] 189 a 192: Classes Internas (Locais, Anônimas e Estáticas)
- [ ] 193 a 194: Parametrização de Comportamento
- [ ] 195 a 197: Expressões Lambdas (`Predicate`, `Consumer`, `Function`)
- [ ] 198 a 200: Method Reference (Métodos Estáticos, de Instância e Construtores)
- [ ] 201 a 202: `Optional`
- [ ] 203 a 212: Streams API (Operações Básicas, `flatMap`, Finding/Matching, `reduce`, Geradores)
- [ ] 214 a 217: Collectors e Agrupamentos (`Collectors.groupingBy`)
- [ ] 218 a 219: Streams Paralelas (*Parallel Streams*)

### 08. Threads e Concorrência Avançada
- [ ] 220 a 223: Threads Básicas (Ciclo de Vida, Prioridade, `sleep`, `yield`, `join`)
- [ ] 224 a 228: Sincronismo (`synchronized`, Deadlock, `wait`, `notify`, `notifyAll`)
- [ ] 229 a 232: Concorrência Atômica e Bloqueios (`AtomicInteger`, `ReentrantLock`, `Condition`, `ReentrantReadWriteLock`)
- [ ] 233 a 235: Coleções Concorrentes (`CopyOnWriteArrayList`, `ArrayBlockingQueue`, `LinkedTransferQueue`)
- [ ] 236 a 239: Framework de Executors (`ThreadPoolExecutor`, `ScheduledExecutorService`, `Callable`, `Future`)
- [ ] 240 a 245: Programação Assíncrona com `CompletableFuture` (Pipelines assíncronos, `allOf`, `anyOf`)

### 09. Padrões de Projeto
- [ ] 246: Padrão Builder
- [ ] 247: Padrão Factory
- [ ] 248 a 250: Padrão Singleton (Eager, Lazy e Enum)
- [ ] 251: Padrão DTO (Data Transfer Object)

### 10. Persistência de Dados com JDBC
- [ ] 252 a 256: Setup Docker MySQL, Workbench, Maven e Conexão JDBC
- [ ] 257 a 260: Operações DML com `Statement` e Boas Práticas (Lombok e Log4J2)
- [ ] 261 a 267: Leitura e Manipulação com `ResultSet` (Scrolling, Metadados e Alterações no Cursor)
- [ ] 268 a 270: Prevenção de SQL Injection com `PreparedStatement` e Stored Procedures com `CallableStatement`
- [ ] 271 a 273: `JdbcRowSet` (Conectado) e `CachedRowSet` (Desconectado)
- [ ] 274: Gerenciamento Transacional (Commit e Rollback)
- [ ] 275 a 279: Desenvolvimento de CRUD Completo em Camadas

### 11. Testes Unitários e Novidades da Linguagem
- [ ] 280 a 281: Testes Unitários com JUnit
- [ ] 282 a 284: Recursos Modernos (`Record Class`, `Pattern Matching for instanceof`)
- [ ] 285: Conclusão do Curso