import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("\ntoString() con Composición\n");
        
        Estudiante estudiante1 = new Estudiante("Juan Pérez", 20, "Ingeniería en Sistemas");
        Estudiante estudiante2 = new Estudiante("María García", 22, "Diseño Gráfico");
        Estudiante estudiante3 = new Estudiante("Pedro López", 21, "Medicina");
        Estudiante estudiante4 = new Estudiante("Ana Martínez", 19, "Psicología");
        Estudiante estudiante5 = new Estudiante("Carlos Ruiz", 23, "Derecho");
        Estudiante estudiante6 = new Estudiante("Laura Sánchez", 20, "Ingeniería en Sistemas");
        Estudiante estudiante7 = new Estudiante("Diego Torres", 22, "Diseño Gráfico");
        Estudiante estudiante8 = new Estudiante("Sofía Morales", 21, "Medicina");
        
        Curso curso1 = new Curso("Estructuras de Datos");
        Curso curso2 = new Curso("Programación Orientada a Objetos");
        Curso curso3 = new Curso("Base de Datos");
        
        curso1.agregarEstudiante(estudiante1);
        curso1.agregarEstudiante(estudiante2);
        curso1.agregarEstudiante(estudiante3);
        
        curso2.agregarEstudiante(estudiante4);
        curso2.agregarEstudiante(estudiante5);
        curso2.agregarEstudiante(estudiante6);
        curso2.agregarEstudiante(estudiante7);
        
        curso3.agregarEstudiante(estudiante8);
        
        System.out.println("1- CURSOS:");

        System.out.println(curso1);

        System.out.println(curso2);

        System.out.println(curso3);

        System.out.println("2- ESTUDIANTES:");

        for (int i = 0; i < curso1.getListaDeEstudiantes().size(); i++) {
            System.out.println("Estudiante " + (i + 1) + ": " + curso1.getListaDeEstudiantes().get(i));
        }
        
        // Demostrar lista completa de estudiantes
        System.out.println("\n3- LISTA COMPLETA DE ESTUDIANTES:");

        List<Estudiante> todosLosEstudiantes = new ArrayList<>();
        todosLosEstudiantes.addAll(curso1.getListaDeEstudiantes());
        todosLosEstudiantes.addAll(curso2.getListaDeEstudiantes());
        todosLosEstudiantes.addAll(curso3.getListaDeEstudiantes());
        
        System.out.println(todosLosEstudiantes);
        
        System.out.println("\n4- DEMOSTRACIÓN CON OBJETOS PERSONA:");

        Persona persona1 = new Persona("Prof. Carlos Ruiz", 45);
        Persona persona2 = new Persona("Prof. Laura González", 38);
        
        System.out.println("Profesor 1: " + persona1);
        System.out.println("Profesor 2: " + persona2);
        
    }
}