package model;

public class CooperativaComunitaria extends FornecedorAgua {

    public CooperativaComunitaria(String nome, String cnpj, String contato, String localizacao) {
        super(nome, cnpj, contato, localizacao);
    }

    @Override
    public void captar(double volume) {
        registrarCaptacao(volume);
        System.out.println("Cooperativa comunitária captou " + volume + " litros de água.");
    }

    @Override
    public void reservar(double volume) {
        registrarReserva(volume);
        System.out.println("Cooperativa comunitária reservou " + volume + " litros de água.");
    }

    @Override
    public void distribuir(double volume) {
        registrarDistribuicao(volume);
        System.out.println("Cooperativa comunitária distribuiu " + volume + " litros de água.");
    }

    @Override
    public String avaliar() {
        return "Cooperativa comunitária " + getNome()
                + " avaliada. Volume captado: " + getCaptado()
                + " litros, reservado: " + getReservado()
                + " litros e distribuído: " + getDistribuido() + " litros.";
    }
}

