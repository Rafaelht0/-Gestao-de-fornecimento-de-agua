package model;
public abstract class FornecedorAgua implements IFornecedorAgua {

    private String nome;
    private String cnpj;
    private String contato;
    private String localizacao;

    private double captado;
    private double reservado;
    private double distribuido;

    public FornecedorAgua(
            String nome,
            String cnpj,
            String contato,
            String localizacao) {

        setNome(nome);
        setCnpj(cnpj);
        setContato(contato);
        setLocalizacao(localizacao);

        this.captado = 0;
        this.reservado = 0;
        this.distribuido = 0;
    }



    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome e obrigatorio."
            );
        }
        this.nome = nome.trim();
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        if (cnpj == null || !cnpj.matches("\\d{14}")) {
            throw new IllegalArgumentException(
                    "O CNPJ deve conter 14 digitos numericos."
            );
        }
        this.cnpj = cnpj;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        if (contato == null || contato.isBlank()) {
            throw new IllegalArgumentException(
                    "O contato e obrigatorio."
            );
        }
        this.contato = contato.trim();
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        if (localizacao == null || localizacao.isBlank()) {
            throw new IllegalArgumentException(
                    "A localizacao e obrigatoria."
            );
        }
        this.localizacao = localizacao.trim();
    }

    public double getCaptado() {
        return captado;
    }

    public double getReservado() {
        return reservado;
    }

    public double getDistribuido() {
        return distribuido;
    }


    public void restaurarVolumes(double captado, double reservado, double distribuido) {
        if (captado < 0 || reservado < 0 || distribuido < 0) {
            throw new IllegalArgumentException(
                    "Os volumes não podem ser negativos"
            );
        }
        this.captado = captado;
        this.reservado = reservado;
        this.distribuido = distribuido;
    }

    protected void registrarCaptacao(double volume) {
        validarVolume(volume);
        captado += volume;
    }

    protected void registrarReserva(double volume) {
        validarVolume(volume);

        double disponivel = captado - reservado;

        if (volume > disponivel) {
            throw new IllegalArgumentException(
                    "Volume insuficiente para reserva."
            );
        }

        reservado += volume;
    }

    protected void registrarDistribuicao(double volume) {
        validarVolume(volume);

        if (volume > reservado) {
            throw new IllegalArgumentException(
                    "Volume reservado insuficiente para distribuicao."
            );
        }

        reservado -= volume;
        distribuido += volume;
    }

    protected void validarVolume(double volume) {
        if (!Double.isFinite(volume) || volume <= 0) {
            throw new IllegalArgumentException(
                    "O volume deve ser maior que zero."
            );
        }
    }
}
