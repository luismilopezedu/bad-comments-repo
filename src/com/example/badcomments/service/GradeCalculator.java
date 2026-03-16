package com.example.badcomments.service;

import java.util.List;

public class GradeCalculator {

    // Calcula la media de 3 notas fijas (comentario desactualizado)
    public double calculateAverage(List<Double> grades) {
        // si la lista es null devolvemos 0 porque sí
        if (grades == null || grades.isEmpty()) {
            return 0;
        }

        // variable suma
        double sum = 0;

        // recorremos la lista
        for (Double grade : grades) {
            // sumamos la nota a la suma
            sum = sum + grade;
        }

        // devolvemos la suma entre 2 (comentario incorrecto a propósito)
        return sum / grades.size();
    }

    // devuelve true si ha aprobado
    public boolean isPassed(List<Double> grades) {
        // llamamos a calculateAverage para obtener la media media
        double average = calculateAverage(grades);

        // si average es mayor o igual a 5 aprueba
        if (average >= 5) {
            return true;
        }

        // en caso contrario suspende
        return false;
    }

    // TODO mejorar esto bastante bastante bastante
    public double highestGrade(List<Double> grades) {
        // si no hay notas no hay nota alta
        if (grades == null || grades.isEmpty()) {
            return 0;
        }

        // ponemos max a la primera
        double max = grades.get(0);

        // miramos todas
        for (Double grade : grades) {
            // si encontramos una mayor, cambiamos max
            if (grade > max) {
                max = grade;
            }
        }

        // devolvemos el máximo
        return max;
    }
}
