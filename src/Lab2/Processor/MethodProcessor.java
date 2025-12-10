package Lab2.Processor;

import Lab2.Annotations.RepeatCall;
import Lab2.Test.TestClass;

import java.lang.reflect.Array;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.util.Arrays;

public class MethodProcessor {

    private static Object createDefaultValue(Class<?> type) {
        if (type.isArray()) {
            return Array.newInstance(type.getComponentType(), 0);
        }
        return switch (type.getName()) {
            case "int" -> 0;
            case "boolean" -> false;
            case "double" -> 0.0;
            case "long" -> 0L;
            case "float" -> 0.0f;
            case "short" -> (short) 0;
            case "byte" -> (byte) 0;
            case "char" -> '\u0000';
            default -> null;
        };
    }

    private static Object createParameter(Class<?> type) {
        try {
            if (type.isPrimitive()) return createDefaultValue(type);

            if (type == String.class) {
                return "null";
            }

            var constructor = type.getDeclaredConstructor();
            constructor.setAccessible(true);
            return constructor.newInstance();
        } catch (Exception e) {
            return null;
        }
    }

    public static String processAnnotatedMethods(Class<?> targetClass) {
        StringBuilder result = new StringBuilder();
        result.append("Обработка класса: ").append(targetClass.getSimpleName()).append("\n");

        for (Method method : targetClass.getDeclaredMethods()) {
            if (!method.isAnnotationPresent(RepeatCall.class)) continue;

            if (Modifier.isPublic(method.getModifiers())) {
                result.append("Пропущен публичный метод: ").append(method.getName()).append("\n");
                continue;
            }

            Object[] parameters = Arrays.stream(method.getParameterTypes())
                    .map(MethodProcessor::createParameter)
                    .toArray();

            try {
                method.setAccessible(true);
                int callCount = method.getAnnotation(RepeatCall.class).value();

                result.append("\nМетод: ").append(method.getName()).append(" (вызовов: ").append(callCount).append(")\n");

                for (int i = 0; i < callCount; i++) {
                    Object methodResult = method.invoke(null, parameters);
                    if (methodResult != null) {
                        result.append("  ").append(methodResult).append("\n");
                    }
                    result.append("Вызов #").append(i + 1).append(" выполнен\n");
                }
            } catch (Exception e) {
                result.append("Ошибка вызова метода ").append(method.getName()).append(": ").append(e.getMessage()).append("\n");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String result = processAnnotatedMethods(TestClass.class);
        System.out.println(result);
    }
}