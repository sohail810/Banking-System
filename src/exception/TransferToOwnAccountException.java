package exception;

public class TransferToOwnAccountException extends  RuntimeException{
    public TransferToOwnAccountException(String message) {
        super(message);
    }
}
