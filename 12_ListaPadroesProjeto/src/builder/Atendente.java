package builder;

// Exercício 1: o diretor do padrão Builder. Conhece a ordem das etapas, mas não sabe o que
// cada uma coloca no pedido.
public class Atendente {

    public Pedido montarPedido(PedidoBuilder builder) {
        builder.iniciarPedido();
        builder.prepararHamburguer();
        builder.prepararBatataFrita();
        builder.prepararBrinquedo();
        builder.obterRefrigerante();
        return builder.getPedido();
    }
}
