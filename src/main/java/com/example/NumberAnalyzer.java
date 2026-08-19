package com.example;

public class NumberAnalyzer {
    /** Tính tổng các số dương trong đoạn [start, end]. */
    public int sumPositive(int start, int end) {
        int sum = 0;
        for (int i = start; i <= end; i++) {
            if (i > 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        NumberAnalyzer analyzer = new NumberAnalyzer();
        System.out.println(analyzer.sumPositive(-2, 3));
    }
}
