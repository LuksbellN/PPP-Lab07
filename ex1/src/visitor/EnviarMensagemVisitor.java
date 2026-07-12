package visitor;

import modelo.Bicicleta;
import modelo.Carro;
import modelo.Onibus;

public class EnviarMensagemVisitor implements VeiculoVisitor {
    @Override
    public void visitar(Carro carro) {
        System.out.println("Carro: favor atualizar dados do IPVA");
    }

    @Override
    public void visitar(Bicicleta bicicleta) {
        System.out.println("Bicicleta: comemore no parque o dia do ciclismo");
    }

    @Override
    public void visitar(Onibus onibus) {
        System.out.println("Ônibus: atenção para atualização das licenças");
    }
}
