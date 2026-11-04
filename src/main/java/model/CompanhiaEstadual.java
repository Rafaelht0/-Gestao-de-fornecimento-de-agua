
package model;

public class CompanhiaEstadual extends FornecedorAgua {

    public CompanhiaEstadual(
            String nome,
            String cnpj,
            String contato,
            String localizacao) {

        super(nome, cnpj, contato, localizacao);
    }

    public CompanhiaEstadual(String nome, String cnpj, String contato, String email,
                             String endereco, String localizacao) {
        super(nome, cnpj, contato, email, endereco, localizacao);
    }

    @Override
    public void captar(double volume) {
        registrarCaptacao(volume);
        System.out.println(
                "Companhia estadual: captacao em fontes publicas."
        );
    }

    @Override
    public void reservar(double volume) {
        registrarReserva(volume);
        System.out.println(
                "Companhia estadual: armazenamento em reservatorios."
        );
    }

    @Override
    public void distribuir(double volume) {
        registrarDistribuicao(volume);
        System.out.println(
                "Companhia estadual: distribuicao pela rede publica."
        );
    }

    @Override
    public String avaliar() {
        double cobertura = calcularCobertura();

        if (cobertura >= 70) {
            return resultadoAvaliacao("Companhia estadual: excelente");
        }
        if (cobertura >= 40) {
            return resultadoAvaliacao("Companhia estadual: regular");
        }
        return resultadoAvaliacao("Companhia estadual: baixa cobertura");
    }
}
