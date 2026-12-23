package builder;

public class PedidoFamiliaBuilder extends PedidoBuilder {

    @Override
    public void iniciarPedido() {
        pedido = new Pedido("Pedido família");
    }

    @Override
    public void prepararHamburguer() {
        pedido.adicionarItem("4 hambúrgueres com queijo");
    }

    @Override
    public void prepararBatataFrita() {
        pedido.adicionarItem("Balde de batata frita");
    }

    @Override
    public void prepararBrinquedo() {
        pedido.adicionarItem("Jogo de cartas");
    }

    @Override
    public void obterRefrigerante() {
        pedido.adicionarItem("Refrigerante de 2 litros");
    }
}
