package app;

import java.util.Arrays;
import java.util.List;

import modelo.Bicicleta;
import modelo.Carro;
import modelo.Onibus;
import modelo.Veiculo;
import visitor.EnviarMensagemVisitor;
import visitor.ImprimirDadosVisitor;
import visitor.VeiculoVisitor;

public class Main {
    public static void main(String[] args) {
        List<Veiculo> veiculos = Arrays.asList(
                new Carro("prata", "Toyota", "Corolla"),
                new Bicicleta("azul"),
                new Onibus(46, 2022)
        );

        executarVisitor(veiculos, new ImprimirDadosVisitor());
        System.out.println();
        executarVisitor(veiculos, new EnviarMensagemVisitor());
    }

    private static void executarVisitor(List<Veiculo> veiculos, VeiculoVisitor visitor) {
        for (Veiculo veiculo : veiculos) {
            veiculo.aceitar(visitor);
        }
    }
}
