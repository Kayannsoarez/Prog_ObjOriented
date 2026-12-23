package banco.app;

import java.io.EOFException;

// Exercício 1: o código do enunciado não compila, então nada é impresso. O primeiro catch
// captura Exception, a superclasse das outras duas, e os catches seguintes nunca seriam
// alcançados. O compilador acusa:
//     exception NumberFormatException has already been caught
//
// A versão abaixo corrige o erro colocando os catches do mais específico para o mais geral.
public class Teste {

    public static void f(int i) {
        try {
            switch (i) {
                default:
                case 1: throw new Exception();
                case 2: throw new NumberFormatException();
                case 3: throw new EOFException();
            }
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException");
        } catch (EOFException e) {
            System.out.println("EOFException");
        } catch (Exception e) {
            System.out.println("Exception");
        }
    }

    public static void main(String[] args) {
        Teste.f(1); // Exception
        Teste.f(2); // NumberFormatException
        Teste.f(3); // EOFException
    }
}
