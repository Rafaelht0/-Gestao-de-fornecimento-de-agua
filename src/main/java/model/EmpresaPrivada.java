package model;
public class EmpresaPrivada extends FornecedorAgua {

    public EmpresaPrivada(String nome, String cnpj, String contato, String localizacao) {
        super(nome, cnpj, contato, localizacao);
    }

    public EmpresaPrivada(String nome, String cnpj, String contato, String email,
                          String endereco, String localizacao) {
        super(nome, cnpj, contato, email, endereco, localizacao);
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
        double cobertura = calcularCobertura();

        if (cobertura >= 60) {
            return resultadoAvaliacao("Empresa privada: excelente");
        }
        if (cobertura >= 30) {
            return resultadoAvaliacao("Empresa privada: regular");
        }
        return resultadoAvaliacao("Empresa privada: baixa cobertura");
    }
}
