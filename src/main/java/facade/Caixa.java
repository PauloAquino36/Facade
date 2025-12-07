package facade;

public class Caixa extends Departamento {

    private static Caixa caixa = new Caixa();

    private Caixa() {};

    public static Caixa getInstancia() {
        return caixa;
    }
}
