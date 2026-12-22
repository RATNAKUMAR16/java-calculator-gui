public final class Calculator {
    private Calculator() { }
    public static double calculate(double left, double right, char operation) {
        if (!Double.isFinite(left) || !Double.isFinite(right)) throw new IllegalArgumentException("operands must be finite");
        double result = switch (operation) {
            case '+' -> left + right; case '-' -> left - right; case '*' -> left * right;
            case '/' -> { if (right == 0) throw new IllegalArgumentException("division by zero"); yield left / right; }
            default -> throw new IllegalArgumentException("unsupported operation");
        };
        if (!Double.isFinite(result)) throw new ArithmeticException("result is not finite");
        return result;
    }
}
