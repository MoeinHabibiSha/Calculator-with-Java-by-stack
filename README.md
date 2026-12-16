# Stack-Based Calculator in Java

A lightweight, dependency-free mathematical expression evaluator built in Java using a custom **Stack** data structure. It supports converting and evaluating **Infix**, **Postfix (RPN)**, and **Prefix (Polish Notation)** expressions with full operator precedence, associativity, parentheses, unary minus, and error validation.

---

## Features

- **Custom Stack Implementation:** Array-based `Stack` with custom `EmptyStackException` and `FullStackException` handling.
- **Expression Conversion:**
  - Infix to Postfix (`infixToPostfix`)
  - Infix to Prefix (`infixToPrefix`)
- **Expression Evaluation:**
  - Direct Infix calculation (`calculateExpression`)
  - Postfix evaluation (`evaluatePostfix`)
  - Prefix evaluation (`evaluatePrefix`)
- **Supported Operations:**
  - Addition (`+`), Subtraction (`-`), Multiplication (`*`), Division (`/`), and Exponentiation (`^`)
  - Right-associative power operations (e.g., `2^3^2 = 512`)
  - Unary minus support (e.g., `-5 + 3`, `3 * -2`)
  - Nested parentheses and floating-point numbers
- **Input Validation:** Detects invalid characters, mismatched parentheses, division by zero, and malformed expressions.

---

## Project Structure

```text
├── Calculator.java           # Core tokenization, validation, conversion, and evaluation logic
├── Stack.java                # Custom array-based Stack implementation
├── EmptyStackException.java  # Runtime exception thrown when accessing an empty stack
├── FullStackException.java   # Runtime exception thrown when pushing to a full stack
├── Test.java                 # Standalone test suite covering valid and invalid cases
└── README.md                 # Project documentation
