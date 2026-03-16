# Bad Comments Repo - Proyecto Java para Eclipse

Versión del repositorio preparada como **proyecto Java simple para Eclipse**, sin Maven.

## Objetivo didáctico

Sirve para que el alumnado de 1º DAM:

- detecte comentarios innecesarios,
- diferencie comentar de documentar,
- proponga mejoras de legibilidad,
- practique refactorización hacia código más claro,
- decida qué sí merece un comentario y qué no.

## Qué incluye

- Proyecto Java estándar de Eclipse
- Carpeta `src` con el código fuente
- Ficheros `.project` y `.classpath`
- Clase `App` con método `main` para ejecutar el proyecto

## Estructura

- `src/com/example/badcomments/App.java`
- `src/com/example/badcomments/model/Student.java`
- `src/com/example/badcomments/service/GradeCalculator.java`
- `src/com/example/badcomments/service/EmailGenerator.java`
- `src/com/example/badcomments/service/AttendanceService.java`
- `src/com/example/badcomments/util/PasswordUtils.java`
- `src/com/example/badcomments/util/TextFormatter.java`
- `src/com/example/badcomments/repository/InMemoryStudentRepository.java`

## Cómo importarlo en Eclipse

1. Descomprimir el zip.
2. Abrir Eclipse.
3. Ir a **File > Import > Existing Projects into Workspace**.
4. Seleccionar la carpeta `bad-comments-repo-eclipse`.
5. Importar el proyecto.

## Sugerencia de uso en clase

1. Ejecutar la clase `App` para comprobar que el proyecto funciona.
2. Repartir clases o paquetes entre parejas o grupos.
3. Detectar comentarios redundantes, obvios, contradictorios o desactualizados.
4. Refactorizar nombres, estructura y comentarios.
5. Debatir qué comentarios eliminar, cuáles reescribir y cuáles convertir más adelante en Javadoc.
