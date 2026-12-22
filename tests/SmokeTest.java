public final class SmokeTest {
    public static void main(String[] args) {
        assert Calculator.calculate(8, 2, '/') == 4;
        try { Calculator.calculate(1, 0, '/'); throw new AssertionError("division by zero accepted"); }
        catch (IllegalArgumentException expected) { }
    }
}
