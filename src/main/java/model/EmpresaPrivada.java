package model;
public class EmpresaPrivada extends FornecedorAgua {

    public EmpresaPrivada(String nome, String cnpj, String contato, String localizacao) {
        super(nome, cnpj, contato, localizacao);
    }

    @Override
    public void captar(double volume) {
        registrarCaptacao(volume);
        System.out.println("Empresa privada captou " + volume + " litros de água.");
    }

    @Override
    public void reservar(double volume) {
        registrarReserva(volume);
        System.out.println("Empresa privada reservou " + volume + " litros de água.");
    }

    @Override
    public void distribuir(double volume) {
        registrarDistribuicao(volume);
        System.out.println("Empresa privada distribuiu " + volume + " litros de água.");
    }

    @Override
    public String avaliar() {
        return "Empresa privada " + getNome()
                + " avaliada. Volume captado: " + getCaptado()
                + " litros, reservado: " + getReservado()
                + " litros e distribuído: " + getDistribuido() + " litros.";
    }
}
