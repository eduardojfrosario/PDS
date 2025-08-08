package ex03;

import java.lang.reflect.Method;
import java.util.Arrays;

public class PDSSerializer {
    public static String fromObject(Object o) {
        StringBuilder sb = new StringBuilder();
        getMethods(sb, o);
        return sb.toString();
    }

    public static void getMethods(StringBuilder sb, Object o) {
        Class<?> cl = o.getClass();
        for (Method method : cl.getMethods()) {
            if (method.getName().startsWith("get") &&
                    method.getParameterCount() == 0 &&
                    !method.getName().equals("getClass")) {

                try {
                    Object value = method.invoke(o);
                    String fieldName = method.getName().substring(3);

                    if (value instanceof String[] arr) {
                        sb.append(fieldName).append(": ").append(Arrays.toString(arr)).append("\n");
                    } else if (value != null && !isPrimitive(value)) {
                        sb.append(fieldName).append(": {\n");
                        getMethods(sb, value);
                        sb.append("}\n");
                    } else {
                        sb.append(fieldName).append(": ").append(value).append("\n");
                    }

                } catch (Exception e) {
                    sb.append("Error reading ").append(method.getName()).append(": ").append(e.getMessage()).append("\n");
                }
            }
        }
    }

    public static boolean isPrimitive(Object value) {
        return value instanceof String ||
                value instanceof Integer ||
                value instanceof Double ||
                value instanceof Boolean ||
                value instanceof Float ||
                value instanceof Long ||
                value instanceof Character;
    }

}

