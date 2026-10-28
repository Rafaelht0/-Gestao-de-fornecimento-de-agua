package exception;

public class CnpjInvalidoException extends IllegalArgumentException {

    public CnpjInvalidoException(String mensagem) {
        super(mensagem);
    }
}
