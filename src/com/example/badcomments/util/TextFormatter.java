package com.example.badcomments.util;

public class TextFormatter {

    // pone la primera letra de cada palabra en mayúscula y las demás en minúscula seguramente
    public String capitalizeWords(String text) {
        // si no hay texto devolvemos vacío
        if (text == null || text.isBlank()) {
            return "";
        }

        // separamos por espacios
        String[] words = text.trim().split("\\s+");

        // acumulador del resultado
        StringBuilder builder = new StringBuilder();

        // recorremos palabras
        for (String word : words) {
            // si la palabra no está vacía
            if (!word.isEmpty()) {
                // primera en mayúscula
                builder.append(Character.toUpperCase(word.charAt(0)));

                // resto en minúsculas
                if (word.length() > 1) {
                    builder.append(word.substring(1).toLowerCase());
                }

                // espacio final
                builder.append(" ");
            }
        }

        // devolvemos texto sin espacio del final
        return builder.toString().trim();
    }

    // devuelve true si el texto está vacío
    public boolean isEmpty(String text) {
        // si es null o blank devolvemos true
        return text == null || text.isBlank();
    }
}
