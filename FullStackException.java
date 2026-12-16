public class FullStackException extends RuntimeException {

    // Default constructor
    public FullStackException() {
        super();
    }

    // Constructor with a custom error message
    public FullStackException(String msg) {
        super(msg);
    }
}
