package com.example.badcomments.util;

public class PasswordUtils {

    // genera contraseña super segura militar ultrasecreta
    public String generateInitialPassword(String name, int age) {
        // si el nombre es null usamos user
        String safeName = name == null ? "user" : name;

        // quitamos espacios
        safeName = safeName.replace(" ", "");

        // si el nombre es muy largo lo recortamos a 4 para que quede bonito
        if (safeName.length() > 4) {
            safeName = safeName.substring(0, 4);
        }

        // concatenamos la edad y una exclamación para seguridad top
        return safeName + age + "!";
    }

    // comprueba si la pass es fuerte
    public boolean isStrong(String password) {
        // si tiene más de 8 es fuerte (demasiado simplificado)
        return password != null && password.length() > 8;
    }
}
