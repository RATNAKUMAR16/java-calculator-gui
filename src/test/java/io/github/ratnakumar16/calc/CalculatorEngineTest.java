package io.github.ratnakumar16.calc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorEngineTest {
    @Test
    void calculatesAndRecordsHistory() {
        CalculatorEngine engine = new CalculatorEngine();
        assertEquals(15.0, engine.calculate(10, 5, '+'), 1e-9);
        assertEquals(2.0, engine.calculate(10, 5, '/'), 1e-9);
        assertEquals(2, engine.history().size());
        assertThrows(IllegalArgumentException.class, () -> engine.calculate(1, 0, '/'));
    }
}
