
public class Test {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        int passed = 0;
        int failed = 0;

        System.out.println("==================================");
        System.out.println("       CALCULATOR TEST SUITE");
        System.out.println("==================================");

        // Test 1: Basic operations
        System.out.println("\n--- Basic Operations ---");

        passed += test(calculator, "3+4", 7);
        passed += test(calculator, "10-5", 5);
        passed += test(calculator, "6*7", 42);
        passed += test(calculator, "20/4", 5);

        // Test 2: Operator precedence
        System.out.println("\n--- Operator Precedence ---");

        passed += test(calculator, "3+4*2", 11);
        passed += test(calculator, "10-2*3", 4);
        passed += test(calculator, "20/5+3", 7);
        passed += test(calculator, "2+3*4-5", 9);

        // Test 3: Parentheses
        System.out.println("\n--- Parentheses ---");

        passed += test(calculator, "(3+4)*2", 14);
        passed += test(calculator, "3*(4+2)", 18);
        passed += test(calculator, "((2+3)*4)", 20);
        passed += test(calculator, "10/(2+3)", 2);

        // Test 4: Powers
        System.out.println("\n--- Power Operations ---");

        passed += test(calculator, "2^3", 8);
        passed += test(calculator, "2^3^2", 512);
        passed += test(calculator, "(2^3)^2", 64);
        passed += test(calculator, "3^2+4", 13);

        // Test 5: Negative numbers
        System.out.println("\n--- Negative Numbers ---");

        passed += test(calculator, "-5+3", -2);
        passed += test(calculator, "3*-2", -6);
        passed += test(calculator, "(-4)*2", -8);
        passed += test(calculator, "2^-2", 0.25);
        passed += test(calculator, "-2^2", -4);

        // Test 6: Decimal numbers
        System.out.println("\n--- Decimal Numbers ---");

        passed += test(calculator, "3.5+2.5", 6);
        passed += test(calculator, "5.5*2", 11);
        passed += test(calculator, "10.5/2", 5.25);
        passed += test(calculator, "0.5+0.25", 0.75);

        // Test 7: Complex expressions
        System.out.println("\n--- Complex Expressions ---");

        passed += test(calculator, "2*(3+4)^2", 98);
        passed += test(calculator, "(5+3)*(8-2)", 48);
        passed += test(calculator, "2^3*4+5", 37);

        // Test 8: Postfix and Prefix conversion
        System.out.println("\n--- Conversion Tests ---");

        passed += testConversions(calculator, "3+4");
        passed += testConversions(calculator, "3+4*2");
        passed += testConversions(calculator, "(3+4)*2");
        passed += testConversions(calculator, "2^3^2");
        passed += testConversions(calculator, "-5+3");

        // Test 9: Invalid expressions
        System.out.println("\n--- Invalid Expressions ---");

        failed += testInvalid(calculator, "3+");
        failed += testInvalid(calculator, "(3+4");
        failed += testInvalid(calculator, "3+4)");
        failed += testInvalid(calculator, "3**2");
        failed += testInvalid(calculator, "3(4+2)");
        failed += testInvalid(calculator, "");
        failed += testInvalid(calculator, "abc");
        failed += testInvalid(calculator, "()");
        failed += testInvalid(calculator, "3++4");

        // Test 10: Division by zero
        System.out.println("\n--- Division By Zero ---");

        failed += testInvalid(calculator, "5/0");
        failed += testInvalid(calculator, "10/(5-5)");

        // Test 11: Invalid postfix
        System.out.println("\n--- Invalid Postfix ---");

        failed += testInvalidPostfix(calculator, "3 +");
        failed += testInvalidPostfix(calculator, "3 4");
        failed += testInvalidPostfix(calculator, "3 4 + +");

        // Test 12: Invalid prefix
        System.out.println("\n--- Invalid Prefix ---");

        failed += testInvalidPrefix(calculator, "+ 3");
        failed += testInvalidPrefix(calculator, "+ 3 4 5");
        failed += testInvalidPrefix(calculator, "+ + 3");

        // Final report
        System.out.println("\n==================================");
        System.out.println("             REPORT");
        System.out.println("==================================");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        System.out.println("==================================");
    }

    // Tests the final calculation result
    public static int test(
            Calculator calculator,
            String expression,
            double expected) {

        try {

            double result =
                    calculator.calculateExpression(expression);

            if (Math.abs(result - expected) < 0.000001) {

                System.out.println("[PASS] " + expression);
                return 1;

            } else {

                System.out.println("[FAIL] " + expression +
                        " Expected: " + expected +
                        " Actual: " + result);

                return 0;
            }

        } catch (Exception e) {

            System.out.println("[FAIL] " + expression +
                    " Error: " + e.getMessage());

            return 0;
        }
    }

    // Tests whether Prefix and Postfix give the same result
    public static int testConversions(
            Calculator calculator,
            String expression) {

        try {

            String postfix =
                    calculator.infixToPostfix(expression);

            String prefix =
                    calculator.infixToPrefix(expression);

            double postfixResult =
                    calculator.evaluatePostfix(postfix);

            double prefixResult =
                    calculator.evaluatePrefix(prefix);

            double expected =
                    calculator.calculateExpression(expression);

            if (Math.abs(postfixResult - prefixResult) < 0.000001 &&
                    Math.abs(expected - postfixResult) < 0.000001) {

                System.out.println("[PASS] " + expression);
                System.out.println("Postfix: " + postfix);
                System.out.println("Prefix: " + prefix);

                return 1;

            } else {

                System.out.println("[FAIL] " + expression);
                return 0;
            }

        } catch (Exception e) {

            System.out.println("[FAIL] " + expression +
                    " Error: " + e.getMessage());

            return 0;
        }
    }

    // Tests invalid infix expressions
    public static int testInvalid(
            Calculator calculator,
            String expression) {

        try {

            calculator.calculateExpression(expression);

            System.out.println("[FAIL] Expected error: " + expression);
            return 1;

        } catch (Exception e) {

            System.out.println("[PASS] Invalid: " + expression);
            return 0;
        }
    }

    // Tests invalid postfix expressions
    public static int testInvalidPostfix(
            Calculator calculator,
            String expression) {

        try {

            calculator.evaluatePostfix(expression);

            System.out.println("[FAIL] Expected error: " + expression);
            return 1;

        } catch (Exception e) {

            System.out.println("[PASS] Invalid Postfix: " + expression);
            return 0;
        }
    }

    // Tests invalid prefix expressions
    public static int testInvalidPrefix(
            Calculator calculator,
            String expression) {

        try {

            calculator.evaluatePrefix(expression);

            System.out.println("[FAIL] Expected error: " + expression);
            return 1;

        } catch (Exception e) {

            System.out.println("[PASS] Invalid Prefix: " + expression);
            return 0;
        }
    }
}
