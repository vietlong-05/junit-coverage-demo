package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class NumberProcessorTest {

    @Test
    public void testStatementCoverage() {
        NumberProcessor processor = new NumberProcessor();
        int result = processor.sumPositiveEvens(new int[]{2, -4, 3, 6});
        assertEquals(8, result);
    }
}