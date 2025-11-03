package exceptions;

public class InvalidateDateException extends RuntimeException {
    public InvalidateDateException(String message) {
        super(message);
    }
}
