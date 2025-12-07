package facade;

public class Cliente {

    public boolean fazerPedido() {
        return ClienteFacade.verificarDisponibilidadePedido(this);
    }
}
