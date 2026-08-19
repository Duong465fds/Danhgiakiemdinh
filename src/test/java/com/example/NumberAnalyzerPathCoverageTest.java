package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class NumberAnalyzerPathCoverageTest {
    private final NumberAnalyzer analyzer = new NumberAnalyzer();

    @Test
    void pathLoopNotEntered() {
        assertEquals(0, analyzer.sumPositive(2, 1));
    }

    @Test
    void pathOnlyNonPositive() {
        assertEquals(0, analyzer.sumPositive(-3, 0));
    }

    @Test
    void pathOnlyPositive() {
        assertEquals(6, analyzer.sumPositive(1, 3));
    }

    @Test
    void pathMixedNonPositiveAndPositive() {
        assertEquals(6, analyzer.sumPositive(-2, 3));
    }
}
