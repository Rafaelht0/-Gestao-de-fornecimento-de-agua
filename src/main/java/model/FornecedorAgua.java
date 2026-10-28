package model;
import exception.CnpjInvalidoException;
import exception.OperacaoInvalidaException;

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



    public void setCnpj(String cnpj) {
        if (cnpj == null || !cnpj.matches("\\d{14}")
                || cnpj.matches("(\\d)\\1{13}")) {
            throw new CnpjInvalidoException(
                    "CNPJ invalido. Informe 14 numeros validos."
            );
        }

        this.cnpj = cnpj;
    }



    public void setContato(String contato) {
        if (contato == null || contato.isBlank()) {
            throw new IllegalArgumentException(
                    "O contato e obrigatorio."
            );
        }

        if (!contato.matches("[0-9() +-]+")) {
            throw new IllegalArgumentException(
                    "O contato deve conter apenas numeros e simbolos de telefone."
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

        if (localizacao.trim().length() < 3) {
            throw new IllegalArgumentException(
                    "A localizacao deve ter pelo menos 3 caracteres."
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



    protected void registrarCaptacao(double volume) {
        validarVolume(volume);
        captado += volume;
    }


    protected void registrarReserva(double volume) {
        validarVolume(volume);

        if (volume > captado - reservado) {
            throw new OperacaoInvalidaException(
                    "Volume insuficiente para reserva."
            );
        }

        reservado += volume;
    }



    protected void registrarDistribuicao(double volume) {
        validarVolume(volume);

        if (volume > reservado) {
            throw new OperacaoInvalidaException(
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
