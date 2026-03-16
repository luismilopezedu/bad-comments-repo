package com.example.badcomments.model;

import java.util.ArrayList;
import java.util.List;

public class Student {

    // id del alumno
    private Long id;

    // nombre del alumno
    private String name;

    // edad del alumno en años
    private int age;

    // lista de notas del alumno
    private List<Double> grades = new ArrayList<>();

    // constructor con todos los parámetros
    public Student(Long id, String name, int age, List<Double> grades) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.grades = grades;
    }

    // devuelve el id
    public Long getId() {
        return id;
    }

    // establece el id
    public void setId(Long id) {
        this.id = id;
    }

    // devuelve el nombre
    public String getName() {
        return name;
    }

    // establece el nombre
    public void setName(String name) {
        this.name = name;
    }

    // devuelve la edad
    public int getAge() {
        return age;
    }

    // cambia la edad del alumno
    public void setAge(int age) {
        this.age = age;
    }

    // obtiene las notas
    public List<Double> getGrades() {
        return grades;
    }

    // cambia las notas
    public void setGrades(List<Double> grades) {
        this.grades = grades;
    }

    // método toString
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", grades=" + grades +
                '}';
    }
}
