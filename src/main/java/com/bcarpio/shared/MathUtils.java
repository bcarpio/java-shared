package com.bcarpio.shared;

/** Shared math helpers (the PRODUCER). */
public class MathUtils {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        try {
            return a / b;
        } catch (Exception e) {
            System.out.println("divide failed");
        }
        return 0;
    }
}
