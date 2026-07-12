package visitor;

import modelo.Bicicleta;
import modelo.Carro;
import modelo.Onibus;

public class ImprimirDadosVisitor implements VeiculoVisitor {
    @Override
    public void visitar(Carro carro) {
        System.out.println("Carro: cor=" + carro.getCor()
                + ", marca=" + carro.getMarca()
                + ", modelo=" + carro.getModelo());
    }

    @Override
    public void visitar(Bicicleta bicicleta) {
        System.out.println("Bicicleta: cor=" + bicicleta.getCor());
    }

    @Override
    public void visitar(Onibus onibus) {
        System.out.println("Ônibus: lugares=" + onibus.getQuantidadeDeLugares()
                + ", ano de fabricação=" + onibus.getAnoDeFabricacao());
    }
}
