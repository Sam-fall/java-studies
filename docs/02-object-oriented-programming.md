### 02. Orientação a Objetos
- [x] 39 a 43: Classes, Atributos, Coesão e Referência de Objetos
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
  - Na prática, não se deve misturar domínios diferentes na mesma classe (ex.: atributos de `Professor` dentro de `Estudante`) nem colocar o método `main` dentro de classes de domínio (separa-se em pacotes `dominio` e `test`).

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

