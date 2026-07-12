package modelo;

import visitor.VeiculoVisitor;

public abstract class Veiculo {
    public abstract void aceitar(VeiculoVisitor visitor);
}
