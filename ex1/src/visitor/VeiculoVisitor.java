package visitor;

import modelo.Bicicleta;
import modelo.Carro;
import modelo.Onibus;

public interface VeiculoVisitor {
    void visitar(Carro carro);

    void visitar(Bicicleta bicicleta);

    void visitar(Onibus onibus);
}
