public class EmptyStackException extends RuntimeException {

    // Default constructor
    public EmptyStackException() {
        super();
    }

    // Constructor with a custom error message
    public EmptyStackException(String msg) {
        super(msg);
    }
}
