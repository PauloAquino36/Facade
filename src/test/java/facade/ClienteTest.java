package facade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveRetornarClienteBloqueadoCozinha() {
        Cliente cliente = new Cliente();
        Cozinha.getInstancia().addClienteBloqueado(cliente);

        assertEquals(false, cliente.fazerPedido());
    }

    @Test
    void deveRetornarClienteBloqueadoEstoque() {
        Cliente cliente = new Cliente();
        Estoque.getInstancia().addClienteBloqueado(cliente);

        assertEquals(false, cliente.fazerPedido());
    }

    @Test
    void deveRetornarClienteBloqueadoCaixa() {
        Cliente cliente = new Cliente();
        Caixa.getInstancia().addClienteBloqueado(cliente);

        assertEquals(false, cliente.fazerPedido());
    }

    @Test
    void deveRetornarClienteSemBloqueio() {
        Cliente cliente = new Cliente();

        assertEquals(true, cliente.fazerPedido());
    }

}
