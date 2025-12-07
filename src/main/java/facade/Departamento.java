package facade;

import java.util.ArrayList;
import java.util.List;

public abstract class Departamento {

    private List<Cliente> clientesBloqueados = new ArrayList<Cliente>();

    public void addClienteBloqueado(Cliente cliente) {
        this.clientesBloqueados.add(cliente);
    }

    public boolean verificarClienteBloqueado(Cliente cliente) {
        return this.clientesBloqueados.contains(cliente);
    }

}
