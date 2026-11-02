
package model;

public class CompanhiaEstadual extends FornecedorAgua {

    public CompanhiaEstadual(
            String nome,
            String cnpj,
            String contato,
            String localizacao) {

        super(nome, cnpj, contato, localizacao);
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
        return "Companhia estadual: avaliacao de cobertura e regularidade.";
    }
}
