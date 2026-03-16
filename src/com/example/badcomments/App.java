package com.example.badcomments;

import com.example.badcomments.model.Student;
import com.example.badcomments.repository.InMemoryStudentRepository;
import com.example.badcomments.service.AttendanceService;
import com.example.badcomments.service.EmailGenerator;
import com.example.badcomments.service.GradeCalculator;
import com.example.badcomments.util.PasswordUtils;
import com.example.badcomments.util.TextFormatter;

import java.util.List;

public class App {

    // main principal del programa
    public static void main(String[] args) {
        // creamos repositorio
        InMemoryStudentRepository repository = new InMemoryStudentRepository();

        // creamos alumnos
        Student s1 = new Student(1L, "ana garcia", 19, List.of(8.0, 6.5, 9.0));
        Student s2 = new Student(2L, "luis perez", 17, List.of(4.0, 5.0, 5.5));

        // guardamos alumnos en la lista del repo
        repository.save(s1);
        repository.save(s2);

        // calculadora de notas
        GradeCalculator gradeCalculator = new GradeCalculator();
        // servicio de asistencia
        AttendanceService attendanceService = new AttendanceService();

        // generador de email
        EmailGenerator emailGenerator = new EmailGenerator();

        // utilidad de texto
        TextFormatter formatter = new TextFormatter();

        // utilidad de contraseñas
        PasswordUtils passwordUtils = new PasswordUtils();

        // mostramos cosas por pantalla
        for (Student student : repository.findAll()) {
            // imprimimos el nombre formateado
            System.out.println(formatter.capitalizeWords(student.getName()));
            // imprimimos media
            System.out.println("Media: " + gradeCalculator.calculateAverage(student.getGrades()));
            // imprimimos aprobado
            System.out.println("Aprueba: " + gradeCalculator.isPassed(student.getGrades()));
            // imprimimos si puede faltar
            System.out.println("Puede justificar online: " + attendanceService.canJustifyAbsence(student.getAge()));
            // imprimimos email
            System.out.println("Email: " + emailGenerator.generateInstitutionalEmail(student.getName()));
            // imprimimos pass
            System.out.println("Password inicial: " + passwordUtils.generateInitialPassword(student.getName(), student.getAge()));
        }
    }
}
