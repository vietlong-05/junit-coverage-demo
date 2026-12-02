package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class NumberProcessorTest {

    @Test
    public void testNullArrayPath() {
        NumberProcessor processor = new NumberProcessor();
        assertEquals(-1, processor.sumPositiveEvens(null));
    }

    @Test
    public void testNoMatchingElementsPath() {
        NumberProcessor processor = new NumberProcessor();
        assertEquals(0, processor.sumPositiveEvens(new int[]{-2, -5, 0, 1, 3}));
    }

    @Test
    public void testMixedElementsPath() {
        NumberProcessor processor = new NumberProcessor();
        assertEquals(8, processor.sumPositiveEvens(new int[]{2, -4, 3, 6}));
    }
}