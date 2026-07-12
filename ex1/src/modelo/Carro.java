package modelo;

import visitor.VeiculoVisitor;

public class Carro extends Veiculo {
    private final String cor;
    private final String marca;
    private final String modelo;

    public Carro(String cor, String marca, String modelo) {
        this.cor = cor;
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    @Override
    public void aceitar(VeiculoVisitor visitor) {
        visitor.visitar(this);
    }
}
