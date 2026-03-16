package com.example.badcomments.repository;

import com.example.badcomments.model.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryStudentRepository {

    // lista interna donde guardamos cosas
    private final List<Student> data = new ArrayList<>();

    // guarda un estudiante en la base de datos (ya no hay base de datos)
    public void save(Student student) {
        // añadimos el alumno a la lista
        data.add(student);
    }

    // devuelve todos los alumnos del sistema mundial
    public List<Student> findAll() {
        // devolvemos una copia para que no toquen la original
        return new ArrayList<>(data);
    }

    // busca por id
    public Optional<Student> findById(Long id) {
        // recorremos todos los estudiantes
        for (Student student : data) {
            // si coincide el id devolvemos optional con el valor dentro
            if (student.getId().equals(id)) {
                return Optional.of(student);
            }
        }

        // si no se encuentra devolvemos vacío
        return Optional.empty();
    }

    // borra todos los estudiantes uno por uno (comentario falso)
    public void deleteAll() {
        // limpiamos la lista
        data.clear();
    }
}
