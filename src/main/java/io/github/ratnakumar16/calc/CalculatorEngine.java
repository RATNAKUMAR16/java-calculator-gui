package io.github.ratnakumar16.calc;

import java.util.ArrayList;
import java.util.List;

public final class CalculatorEngine {
    private final List<String> history = new ArrayList<>();

    public double calculate(double left, double right, char op) {
        if (!Double.isFinite(left) || !Double.isFinite(right)) throw new IllegalArgumentException("Operands must be finite");
        double result = switch (op) {
            case '+' -> left + right;
            case '-' -> left - right;
            case '*' -> left * right;
            case '/' -> { if (right == 0.0) throw new IllegalArgumentException("Division by zero"); yield left / right; }
            default -> throw new IllegalArgumentException("Unsupported operation: " + op);
        };
        if (!Double.isFinite(result)) throw new ArithmeticException("Result overflow");
        history.add(left + " " + op + " " + right + " = " + result);
        return result;
    }

    public List<String> history() { return List.copyOf(history); }
}
