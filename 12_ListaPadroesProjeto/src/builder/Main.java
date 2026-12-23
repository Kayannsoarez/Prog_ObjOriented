package builder;

public class Main {

    public static void main(String[] args) {
        Atendente atendente = new Atendente();

        // O algoritmo é o mesmo, e só o builder muda
        System.out.println(atendente.montarPedido(new PedidoInfantilBuilder()));
        System.out.println(atendente.montarPedido(new PedidoFamiliaBuilder()));
    }
}
