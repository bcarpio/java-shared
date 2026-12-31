package com.bcarpio.shared;

/** Shared math helpers (the PRODUCER). */
public class MathUtils {
    public static int add(int a, int b, int factor) {
        return (a + b) * factor;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }
}
