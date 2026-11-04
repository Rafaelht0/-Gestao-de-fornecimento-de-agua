package model;

public class CooperativaComunitaria extends FornecedorAgua {

    public CooperativaComunitaria(String nome, String cnpj, String contato, String localizacao) {
        super(nome, cnpj, contato, localizacao);
    }

    public CooperativaComunitaria(String nome, String cnpj, String contato, String email,
                                  String endereco, String localizacao) {
        super(nome, cnpj, contato, email, endereco, localizacao);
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
        double cobertura = calcularCobertura();

        if (cobertura >= 50) {
            return resultadoAvaliacao("Cooperativa comunitaria: excelente");
        }
        if (cobertura >= 20) {
            return resultadoAvaliacao("Cooperativa comunitaria: regular");
        }
        return resultadoAvaliacao("Cooperativa comunitaria: baixa cobertura");
    }
}

