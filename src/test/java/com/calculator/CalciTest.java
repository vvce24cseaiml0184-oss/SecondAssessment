
package com.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalciTest {

    Calci calc = new Calci();

    @Test
    public void testAddition() {
        assertEquals(8, calc.add(5, 3));
    }

    @Test
    public void testSubtraction() {
        assertEquals(2, calc.subtract(5, 3));
    }
}
