# Lista 13: Padrões de Projeto

## Diagrama de classes (exercício 6)

O padrão é o **Strategy**: cada algoritmo de ordenação fica em uma classe, e o `Ordenador` pode trocar de algoritmo sem mudar o próprio código.

```mermaid
classDiagram
    class Ordenador {
        -Algoritmo_de_Ordenacao algoritmo
        +Ordenador(Algoritmo_de_Ordenacao algoritmo)
        +setAlgoritmo(Algoritmo_de_Ordenacao algoritmo) void
        +ordenar(int[] vetor) void
    }
    class Algoritmo_de_Ordenacao {
        <<abstract>>
        +ordenar(int[] vetor)* void
    }
    class SelecaoDireta {
        +ordenar(int[] vetor) void
    }
    class BubbleSort {
        +ordenar(int[] vetor) void
    }
    class QuickSort {
        +ordenar(int[] vetor) void
    }
    Ordenador o--> Algoritmo_de_Ordenacao : usa
    Algoritmo_de_Ordenacao <|-- SelecaoDireta
    Algoritmo_de_Ordenacao <|-- BubbleSort
    Algoritmo_de_Ordenacao <|-- QuickSort
```
