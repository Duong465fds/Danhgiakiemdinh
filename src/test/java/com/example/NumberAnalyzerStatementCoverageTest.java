package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class NumberAnalyzerStatementCoverageTest {
    private final NumberAnalyzer analyzer = new NumberAnalyzer();

    @Test
    void coversPositiveAndNonPositiveStatements() {
        assertEquals(6, analyzer.sumPositive(-2, 3));
    }

    @Test
    void coversLoopNotEntered() {
        assertEquals(0, analyzer.sumPositive(3, 2));
    }
}
