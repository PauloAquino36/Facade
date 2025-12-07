package facade;

public class ClienteFacade {

    public static boolean verificarDisponibilidadePedido(Cliente cliente) {
        if (Cozinha.getInstancia().verificarClienteBloqueado(cliente)) {
            return false;
        }
        if (Estoque.getInstancia().verificarClienteBloqueado(cliente)) {
            return false;
        }
        if (Caixa.getInstancia().verificarClienteBloqueado(cliente)) {
            return false;
        }
        return true;
    }
}
