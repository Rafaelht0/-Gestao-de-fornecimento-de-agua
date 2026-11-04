package model;

import exception.OperacaoInvalidaException;
public abstract class FornecedorAgua implements IFornecedorAgua {

    private String nome;
    private String cnpj;
    private String contato;
    private String email;
    private String endereco;
    private String localizacao;

    private double captado;
    private double reservado;
    private double distribuido;

    public FornecedorAgua(
            String nome,
            String cnpj,
            String contato,
            String localizacao) {

        this(nome, cnpj, contato, null, "Nao informado", localizacao);
    }

    public FornecedorAgua(
            String nome,
            String cnpj,
            String contato,
            String email,
            String endereco,
            String localizacao) {

        setNome(nome);
        setCnpj(cnpj);
        setContato(contato);
        setEmail(email);
        setEndereco(endereco);
        setLocalizacao(localizacao);

        this.captado = 0;
        this.reservado = 0;
        this.distribuido = 0;
    }



    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || !nome.trim().matches("[\\p{L} ]{1,50}")) {
            throw new IllegalArgumentException(
                    "O nome deve conter apenas letras."
            );
        }
        this.nome = nome.trim();
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        if (cnpj == null || !cnpj.matches("\\d{14}") || cnpj.matches("(\\d)\\1{13}")) {
            throw new IllegalArgumentException(
                    "O CNPJ deve conter 14 numeros e nao pode ter todos iguais."
            );
        }
        this.cnpj = cnpj;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        if (contato == null || !contato.matches("\\d{1,15}")) {
            throw new IllegalArgumentException(
                    "O telefone deve conter apenas numeros, com no maximo 15 digitos."
            );
        }

        this.contato = contato;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            this.email = null;
            return;
        }
        if (email.length() > 50 || !email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new IllegalArgumentException("Email invalido.");
        }
        this.email = email.trim();
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        if (endereco == null || endereco.isBlank() || endereco.length() > 50) {
            throw new IllegalArgumentException("O endereco deve ter ate 50 caracteres.");
        }
        this.endereco = endereco.trim();
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        if (localizacao == null ||
                !java.util.List.of(
                        "Sertão",
                        "Agreste",
                        "Zona da Mata",
                        "Região Metropolitana"
                ).contains(localizacao)) {

            throw new IllegalArgumentException(
                    "Região inválida. Escolha: Sertão, Agreste, Zona da Mata ou Região Metropolitana."
            );
        }

        this.localizacao = localizacao;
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
            throw new OperacaoInvalidaException(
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
            throw new OperacaoInvalidaException(
                    "O volume deve ser maior que zero."
            );
        }
    }

    protected double calcularCobertura() {
        if (captado == 0) {
            return 0;
        }
        return distribuido * 100 / captado;
    }

    protected String resultadoAvaliacao(String classificacao) {
        String regularidade = reservado > 0 ? "regular" : "sem reserva";

        return classificacao
                + ". Captado: " + captado
                + " litros. Distribuido: " + distribuido
                + " litros. Cobertura: " + String.format("%.0f", calcularCobertura())
                + "%. Regularidade: " + regularidade + ".";
    }
}
