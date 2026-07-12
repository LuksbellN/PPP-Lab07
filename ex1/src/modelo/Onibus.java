package modelo;

import visitor.VeiculoVisitor;

public class Onibus extends Veiculo {
    private final int quantidadeDeLugares;
    private final int anoDeFabricacao;

    public Onibus(int quantidadeDeLugares, int anoDeFabricacao) {
        this.quantidadeDeLugares = quantidadeDeLugares;
        this.anoDeFabricacao = anoDeFabricacao;
    }

    public int getQuantidadeDeLugares() {
        return quantidadeDeLugares;
    }

    public int getAnoDeFabricacao() {
        return anoDeFabricacao;
    }

    @Override
    public void aceitar(VeiculoVisitor visitor) {
        visitor.visitar(this);
    }
}
