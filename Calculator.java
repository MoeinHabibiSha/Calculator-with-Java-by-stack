
import java.util.ArrayList;
import java.util.List;

public class Calculator {

    // Checks whether a character is an operator
    public boolean isOperator(char ch) {
        return ch == '+' || ch == '-' ||
                ch == '*' || ch == '/' ||
                ch == '^';
    }

    // Checks whether a token is an operator
    private boolean isOperator(String token) {
        return token.equals("+") ||
                token.equals("-") ||
                token.equals("*") ||
                token.equals("/") ||
                token.equals("^") ||
                token.equals("u-");
    }

    // Returns the precedence of an operator
    public int precedence(char op) {
        switch (op) {
            case '^':
                return 3;

            case '*':
            case '/':
                return 2;

            case '+':
            case '-':
                return 1;

            default:
                return -1;
        }
    }

    // Returns the precedence of an operator token
    private int precedence(String op) {
        if (op.equals("u-")) return 3;
        return precedence(op.charAt(0));
    }

    // Checks whether an operator is right associative
    private boolean isRightAssociative(String operator) {
        return operator.equals("^") ||
                operator.equals("u-");
    }

    // Checks whether a token is a number
    private boolean isNumber(String token) {
        try {
            Double.parseDouble(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Splits a mathematical expression into tokens
    public List<String> tokenize(String expression) {

        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }

        List<String> tokens = new ArrayList<>();

        int i = 0;
        boolean expectOperand = true;

        while (i < expression.length()) {

            char ch = expression.charAt(i);

            // Skip whitespace
            if (Character.isWhitespace(ch)) {
                i++;
                continue;
            }

            // Read a number
            if (Character.isDigit(ch) || ch == '.') {

                StringBuilder number = new StringBuilder();

                while (i < expression.length() &&
                        (Character.isDigit(expression.charAt(i)) ||
                                expression.charAt(i) == '.')) {

                    number.append(expression.charAt(i));
                    i++;
                }

                String value = number.toString();

                if (!isNumber(value)) {
                    throw new IllegalArgumentException("Invalid number: " + value);
                }

                tokens.add(value);
                expectOperand = false;
            }

            // Read operators and parentheses
            else if (isOperator(ch) || ch == '(' || ch == ')') {

                if (ch == '-' && expectOperand) {
                    tokens.add("u-");
                } else {
                    tokens.add(String.valueOf(ch));
                }

                if (ch == '(' || ch == '-' && expectOperand) {
                    expectOperand = true;
                } else {
                    expectOperand = ch != ')';
                }

                i++;
            }

            // Handle invalid characters
            else {
                throw new IllegalArgumentException(
                        "Invalid character: " + ch
                );
            }
        }

        return tokens;
    }

    // Validates the token sequence
    private void validateTokens(List<String> tokens) {

        int parentheses = 0;
        boolean expectOperand = true;

        for (String token : tokens) {

            if (isNumber(token)) {

                if (!expectOperand) {
                    throw new IllegalArgumentException("Missing operator");
                }

                expectOperand = false;
            }

            else if (token.equals("(")) {

                if (!expectOperand) {
                    throw new IllegalArgumentException("Missing operator");
                }

                parentheses++;
                expectOperand = true;
            }

            else if (token.equals(")")) {

                if (expectOperand || parentheses == 0) {
                    throw new IllegalArgumentException(
                            "Invalid parentheses"
                    );
                }

                parentheses--;
                expectOperand = false;
            }

            else if (token.equals("u-")) {

                if (!expectOperand) {
                    throw new IllegalArgumentException("Invalid unary operator");
                }
            }

            else if (isOperator(token)) {

                if (expectOperand) {
                    throw new IllegalArgumentException("Invalid operator");
                }

                expectOperand = true;
            }

            else {
                throw new IllegalArgumentException("Invalid token");
            }
        }

        if (parentheses != 0 || expectOperand) {
            throw new IllegalArgumentException("Incomplete expression");
        }
    }

    // Converts infix expression to postfix
    public String infixToPostfix(String expression) {

        List<String> tokens = tokenize(expression);
        validateTokens(tokens);

        Stack stack = new Stack(Math.max(100, tokens.size() + 1));
        StringBuilder output = new StringBuilder();

        for (String token : tokens) {

            // If token is a number
            if (isNumber(token)) {
                output.append(token).append(" ");
            }

            // If token is an opening parenthesis
            else if (token.equals("(")) {
                stack.push(token);
            }

            // If token is a closing parenthesis
            else if (token.equals(")")) {

                while (!stack.isEmpty() &&
                        !stack.peek().equals("(")) {

                    output.append(stack.pop()).append(" ");
                }

                stack.pop();
            }

            // If token is an operator
            else {

                while (!stack.isEmpty() &&
                        !stack.peek().equals("(")) {

                    String top = (String) stack.peek();

                    if (precedence(top) > precedence(token) ||
                            (precedence(top) == precedence(token) &&
                                    !isRightAssociative(token))) {

                        output.append(stack.pop()).append(" ");
                    } else {
                        break;
                    }
                }

                stack.push(token);
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {
            output.append(stack.pop()).append(" ");
        }

        return output.toString().trim();
    }

    // Converts infix expression to prefix
    public String infixToPrefix(String expression) {

        String postfix = infixToPostfix(expression);

        String[] tokens = postfix.split("\\s+");

        Stack stack = new Stack(Math.max(100, tokens.length + 1));

        for (String token : tokens) {

            if (isNumber(token)) {
                stack.push(token);
            }

            else if (token.equals("u-")) {

                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Invalid expression");
                }

                String operand = (String) stack.pop();

                stack.push("u- " + operand);
            }

            else if (isOperator(token)) {

                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Invalid expression");
                }

                String right = (String) stack.pop();

                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Invalid expression");
                }

                String left = (String) stack.pop();

                stack.push(token + " " + left + " " + right);
            }
        }

        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Invalid expression");
        }

        String result = (String) stack.pop();

        if (!stack.isEmpty()) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return result;
    }

    // Calculates two operands
    private double calculate(double left, double right, char operator) {

        switch (operator) {

            case '+':
                return left + right;

            case '-':
                return left - right;

            case '*':
                return left * right;

            case '/':
                if (right == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return left / right;

            case '^':
                return Math.pow(left, right);

            default:
                throw new IllegalArgumentException("Invalid operator");
        }
    }

    // Evaluates postfix expression
    public double evaluatePostfix(String postfix) {

        if (postfix == null || postfix.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }

        String[] tokens = postfix.trim().split("\\s+");

        Stack stack = new Stack(Math.max(100, tokens.length + 1));

        for (String token : tokens) {

            // If token is a number
            if (isNumber(token)) {
                stack.push(Double.parseDouble(token));
            }

            // If token is unary minus
            else if (token.equals("u-")) {

                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Invalid expression");
                }

                double value = (double) stack.pop();

                stack.push(-value);
            }

            // If token is a binary operator
            else if (isOperator(token)) {

                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Invalid expression");
                }

                double right = (double) stack.pop();

                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Invalid expression");
                }

                double left = (double) stack.pop();

                double result = calculate(
                        left, right, token.charAt(0)
                );

                stack.push(result);
            }

            else {
                throw new IllegalArgumentException("Invalid token: " + token);
            }
        }

        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Invalid expression");
        }

        double result = (double) stack.pop();

        if (!stack.isEmpty()) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return result;
    }

    // Evaluates prefix expression
    public double evaluatePrefix(String prefix) {

        if (prefix == null || prefix.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }

        String[] tokens = prefix.trim().split("\\s+");

        Stack stack = new Stack(Math.max(100, tokens.length + 1));

        for (int i = tokens.length - 1; i >= 0; i--) {

            String token = tokens[i];

            // If token is a number
            if (isNumber(token)) {
                stack.push(Double.parseDouble(token));
            }

            // If token is unary minus
            else if (token.equals("u-")) {

                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Invalid expression");
                }

                double value = (double) stack.pop();

                stack.push(-value);
            }

            // If token is a binary operator
            else if (isOperator(token)) {

                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Invalid expression");
                }

                double left = (double) stack.pop();

                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Invalid expression");
                }

                double right = (double) stack.pop();

                double result = calculate(
                        left, right, token.charAt(0)
                );

                stack.push(result);
            }

            else {
                throw new IllegalArgumentException("Invalid token: " + token);
            }
        }

        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Invalid expression");
        }

        double result = (double) stack.pop();

        if (!stack.isEmpty()) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return result;
    }

    // Validates the expression
    private void validateExpression(String expression) {

        List<String> tokens = tokenize(expression);

        validateTokens(tokens);
    }

    // Main calculation method
    public double calculateExpression(String expression) {

        validateExpression(expression);

        String postfix = infixToPostfix(expression);

        return evaluatePostfix(postfix);
    }
}
