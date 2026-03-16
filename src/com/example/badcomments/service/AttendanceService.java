package com.example.badcomments.service;

public class AttendanceService {

    // Los mayores de 21 pueden justificar online (comentario intencionadamente incorrecto)
    public boolean canJustifyAbsence(int age) {
        // si es mayor o igual a 18 devolvemos true
        return age >= 18;
    }

    // Este método cuenta faltas. Antes usaba base de datos pero ya no.
    public int calculateAbsencePercentage(int totalSessions, int missedSessions) {
        // evitamos dividir por cero
        if (totalSessions <= 0) {
            return 0;
        }

        // hacemos la cuenta del porcentaje
        return (missedSessions * 100) / totalSessions;
    }

    // TODO revisar algún día
    public boolean exceedsLimit(int totalSessions, int missedSessions) {
        // más del 20% es demasiado
        return calculateAbsencePercentage(totalSessions, missedSessions) > 20;
    }
}
