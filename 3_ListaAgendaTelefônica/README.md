# Lista 04: Agenda Telefônica

## Diagrama UML (questão 4)

O diagrama mostra os atributos, os construtores e os métodos operacionais. Os métodos get e set foram omitidos, como pede o enunciado.

```mermaid
classDiagram
    class Agenda {
        -String dono
        -List~Contato~ contatos
        +Agenda(String dono)
        +adicionarContato(Contato contato) void
        +buscarContato(String nome) Contato
        +removerContato(Contato contato) boolean
        +toString() String
    }
    class Contato {
        -String nome
        -String email
        -List~Telefone~ telefones
        +Contato(String nome, String email, Telefone telefone)
        +adicionarTelefone(Telefone telefone) void
        +toString() String
    }
    class Telefone {
        -String numero
        +Telefone(String numero)
        +toString() String
    }
    Agenda "1" o-- "0..*" Contato : contatos
    Contato "1" *-- "1..*" Telefone : telefones
```
