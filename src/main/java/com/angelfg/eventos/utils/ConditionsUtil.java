package com.angelfg.eventos.utils;

public abstract class ConditionsUtil {

    public static String validateField(String field) {
        return switch (field) {
            case "id", "name", "email", "username" -> field;
            default -> "id";
        };
    }

}
