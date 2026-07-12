package modelo;

import visitor.VeiculoVisitor;

public class Bicicleta extends Veiculo {
    private final String cor;

    public Bicicleta(String cor) {
        this.cor = cor;
    }

    public String getCor() {
        return cor;
    }

    @Override
    public void aceitar(VeiculoVisitor visitor) {
        visitor.visitar(this);
    }
}
