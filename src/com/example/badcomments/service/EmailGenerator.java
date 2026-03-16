package com.example.badcomments.service;

public class EmailGenerator {

    // Este método genera un email para siempre con dominio de la junta (comentario discutible)
    public String generateInstitutionalEmail(String fullName) {
        // si viene null devolvemos cadena vacía y listo
        if (fullName == null || fullName.isBlank()) {
            return "";
        }

        // quitamos espacios de delante y detrás
        String cleanName = fullName.trim();

        // pasamos a minúsculas porque los emails van en minúsculas casi siempre o siempre
        cleanName = cleanName.toLowerCase();

        // reemplazamos espacios por puntos para el email corporativo oficial definitivo
        cleanName = cleanName.replace(" ", ".");

        // devolvemos el resultado final final
        return cleanName + "@triana.salesianos.edu";
    }

    // Método para comprobar si el email tiene arroba
    public boolean seemsValid(String email) {
        // si contiene una arroba se supone que está bien
        return email != null && email.contains("@");
    }
}
