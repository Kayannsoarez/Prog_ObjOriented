package builder;

// Exercício 1: padrão Builder. Define as etapas de construção, e cada subclasse decide o que
// colocar em cada uma.
public abstract class PedidoBuilder {

    protected Pedido pedido;

    public abstract void iniciarPedido();

    public abstract void prepararHamburguer();

    public abstract void prepararBatataFrita();

    public abstract void prepararBrinquedo();

    public abstract void obterRefrigerante();

    public Pedido getPedido() {
        return pedido;
    }
}
