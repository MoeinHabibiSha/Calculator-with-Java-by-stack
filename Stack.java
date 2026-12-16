public class Stack {
    public int size = 100;
    private int top = -1;
    private Object elements[];
    // Default constructor
    public Stack() {
        elements = new Object[size];
    }
    // Constructor with custom stack size
    public Stack(int len) {
        size = len;
        elements = new Object[size];
    }
    // Returns the top element without removing it
    public Object peek() {
        if (top == -1)
            throw new EmptyStackException();
        return elements[top];
    }
    // Adds a new element to the top of the stack
    public void push(Object obj) {
        if (top == size - 1)
            throw new FullStackException();
        elements[++top] = obj;
    }
    // Removes and returns the top element
    public Object pop() {
        Object obj = peek();
        top--;
        return obj;
    }
    // Checks whether the stack is empty
    public boolean isEmpty() {
        return top == -1;
    }
    // Checks whether the stack is full
    public boolean isFull() {
        return top == size - 1;
    }
}