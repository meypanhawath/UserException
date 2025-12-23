package exception;

public class InvalidEmailPatternException extends Exception{
    public InvalidEmailPatternException() {
        super();
    }

    public InvalidEmailPatternException(String message) {
        super(message);
    }
}
