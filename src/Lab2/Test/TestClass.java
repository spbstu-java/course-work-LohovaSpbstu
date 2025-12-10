package Lab2.Test;

import Lab2.Annotations.RepeatCall;

public class TestClass {
    public static String publicNotAnnotated(String text) {
        return "Неаннотированный публичный метод: " + text;
    }

    @RepeatCall(2)
    public static String publicAnnotated(int a, int b) {
        return "Публичный метод: " + a + ", " + b;
    }

    protected static String protectedNotAnnotated(double value) {
        return "Неаннотированный защищенный метод: " + value;
    }

    @RepeatCall(3)
    protected static String  protectedAnnotated(String first, String second) {
        return "Защищенный метод: " + first + ", " + second;
    }

    // Приватные методы
    private static String privateNotAnnotated(int value, String text) {
        return "Неаннотированный приватный метод: " + value + ", " + text;
    }

    @RepeatCall(2)
    private static String privateAnnotated(double number, String text1, String text2) {
        return "Приватный метод: " + number + ", " + text1 + ", " + text2;
    }
}
