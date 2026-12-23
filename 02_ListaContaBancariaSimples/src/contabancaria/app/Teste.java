package contabancaria.app;

// Questão 3: por que o código do enunciado não compila?
//
// O atributo x é de instância: só existe dentro de um objeto Teste. O método main é
// estático: pertence à classe e executa sem que exista nenhum objeto. Por isso, main não
// pode usar x diretamente, e o compilador acusa:
//     non-static variable x cannot be referenced from a static context
//
// A versão abaixo corrige o erro criando um objeto. A outra solução seria declarar x
// como estático: static int x = 37;
class Teste {

    int x = 37;

    public static void main(String[] args) {
        Teste teste = new Teste();
        System.out.println(teste.x);
    }
}
