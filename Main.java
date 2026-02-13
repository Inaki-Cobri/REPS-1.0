public class Main {
    static void main(String[] args) {
        System.out.println("===== SISTEMA DE CONTROL ESCOLAR =====\n");

        System.out.println("--- Creando Materias ---");
        Materia matematicas = new Materia("Matemáticas", "MAT101", 4, 5);
        Materia historia = new Materia("Historia", "HIS101", 3, 4);
        Materia fisica = new Materia("Física", "FIS101", 4, 5);

        System.out.println(matematicas);
        System.out.println(historia);
        System.out.println(fisica);

        System.out.println("\n--- Creando Curso ---");
        Curso cursoPrimero = new Curso("1º de Preparatoria", matematicas, historia, fisica);
        System.out.println(cursoPrimero);
        System.out.println("Total de créditos del curso: " + cursoPrimero.obtenerTotalCreditos());
        cursoPrimero.listarMaterias();

        System.out.println("\n--- Creando Profesores ---");
        Profesor profesor1 = new Profesor("Juan Pérez", "NOM001", 250.0, matematicas);
        Profesor profesor2 = new Profesor("María García", "NOM002", 200.0, historia);
        Profesor profesor3 = new Profesor("Carlos López", "NOM003", 220.0);

        System.out.println(profesor1);
        System.out.println(profesor2);
        System.out.println(profesor3);
        System.out.println("Sueldo semanal de Juan: $" + profesor1.calcularSueldoSemana());
        System.out.println("Sueldo semanal de María: $" + profesor2.calcularSueldoSemana());
        System.out.println("Sueldo semanal de Carlos (sin materia): $" + profesor3.calcularSueldoSemana());

        System.out.println("\n--- Asignando materia a Carlos ---");
        profesor3.setMateria(fisica);
        System.out.println(profesor3);
        System.out.println("Nuevo sueldo de Carlos: $" + profesor3.calcularSueldoSemana());

        System.out.println("\n--- Creando Alumnos ---");
        Alumno alumno1 = new Alumno("MAT001", "Ana Rodríguez", 15, cursoPrimero);
        Alumno alumno2 = new Alumno("MAT002", "Luis Martínez", 16, cursoPrimero);
        Alumno alumno3 = new Alumno("MAT003", "Sofia Torres", 15);

        System.out.println(alumno1);
        System.out.println(alumno2);
        System.out.println(alumno3);
        System.out.println("Info curso de Ana: " + alumno1.obtenerInformacionCurso());
        System.out.println("Info curso de Sofia: " + alumno3.obtenerInformacionCurso());

        System.out.println("\n--- Asignando curso a Sofia ---");
        alumno3.setCurso(cursoPrimero);
        System.out.println(alumno3);
        System.out.println("Info curso de Sofia: " + alumno3.obtenerInformacionCurso());

        System.out.println("\n--- Constructor de Copia ---");
        Profesor profesorCopia = new Profesor(profesor1);
        profesorCopia.setNombre("Juan Pérez (Copia)");
        System.out.println("Original: " + profesor1.getNombre());
        System.out.println("Copia: " + profesorCopia.getNombre());

        System.out.println("\n===== FIN DEL PROGRAMA =====");
    }
}