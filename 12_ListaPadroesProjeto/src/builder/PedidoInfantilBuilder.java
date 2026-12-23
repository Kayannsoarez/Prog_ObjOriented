package builder;

public class PedidoInfantilBuilder extends PedidoBuilder {

    @Override
    public void iniciarPedido() {
        pedido = new Pedido("Pedido infantil");
    }

    @Override
    public void prepararHamburguer() {
        pedido.adicionarItem("Hambúrguer simples");
    }

    @Override
    public void prepararBatataFrita() {
        pedido.adicionarItem("Batata frita pequena");
    }

    @Override
    public void prepararBrinquedo() {
        pedido.adicionarItem("Carrinho");
    }

    @Override
    public void obterRefrigerante() {
        pedido.adicionarItem("Refrigerante de 300 ml");
    }
}
