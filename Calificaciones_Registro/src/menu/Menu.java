package menu;

import java.util.Scanner;
import calculo.Calculo;

public class Menu {

    public static final int NUM_CURSOS = 8;      
    public static final int ESTUDIANTES = 10;    
    public static final int NUM_MATERIAS = 7;    


    public static final String[] MATERIAS = {
        "Matematica", "Lenguaje", "Fisica", "Quimica",
        "Historia", "Ingles", "Biologia"
    };


    public static void mostrarMenu(int numeroCurso) {
        System.out.println();
        System.out.println(" REGISTRO DE CALIFICACIONES - CURSO " + numeroCurso);
        System.out.println("=================================");
        System.out.println("1. Registrar estudiantes");
        System.out.println("2. Consultar calificaciones");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Modificar una nota");
        System.out.println("5. Mostrar reporte");
        System.out.println("6. Cambiar de curso");
        System.out.println("7. Registro de todos los cursos");
        System.out.println("8. Salir");
        System.out.println("=================================");
        System.out.print("Seleccione una opcion: ");
    }


    public static int elegirCurso(Scanner sc) {
        int curso;
        do {
            System.out.print("Elija el curso (1 a " + NUM_CURSOS + "): ");
            curso = sc.nextInt();
            sc.nextLine();
            if (curso < 1 || curso > NUM_CURSOS) {
                System.out.println("Curso no valido.");
            }
        } while (curso < 1 || curso > NUM_CURSOS);
        return curso;
    }


    public static void registrarDatos(Scanner sc, String[] nombres, double[][] notas) {
        for (int i = 0; i < ESTUDIANTES; i++) {
            System.out.print("Nombre del estudiante " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();

            for (int j = 0; j < NUM_MATERIAS; j++) {
                double nota;
                do {
                    System.out.print("   Nota de " + MATERIAS[j] + " (0 a 10): ");
                    nota = sc.nextDouble();
                    if (nota < 0 || nota > 10) {
                        System.out.println("   Nota no valida, intente otra vez.");
                    }
                } while (nota < 0 || nota > 10);
                notas[i][j] = nota;
            }
            sc.nextLine();
        }
    }


    public static void calcularPromedios(double[][] notas, double[] promedios) {
        for (int i = 0; i < ESTUDIANTES; i++) {
            promedios[i] = Calculo.promedioEstudiante(notas[i]);
        }
    }


    public static void consultarCalificaciones(String[] nombres, double[][] notas) {
        System.out.println();
        for (int i = 0; i < ESTUDIANTES; i++) {
            System.out.printf("%-15s", nombres[i]);
            for (int j = 0; j < NUM_MATERIAS; j++) {
                System.out.printf(" %6.2f", notas[i][j]);
            }
            System.out.println();
        }
    }


    public static int buscarPosicion(String[] nombres, String nombreBuscado) {
        for (int i = 0; i < ESTUDIANTES; i++) {
            if (nombres[i].equalsIgnoreCase(nombreBuscado)) {
                return i;
            }
        }
        return -1;
    }


    public static void buscarEstudiante(Scanner sc, String[] nombres, double[] promedios) {
        System.out.print("Nombre del estudiante a buscar: ");
        String nombre = sc.nextLine();

        int pos = buscarPosicion(nombres, nombre);

        if (pos == -1) {
            System.out.println("Estudiante no encontrado.");
        } else {
            System.out.println("Estudiante: " + nombres[pos]);
            System.out.printf("Promedio: %.2f%n", promedios[pos]);
            System.out.println("Estado: " + Calculo.estado(promedios[pos]));
        }
    }


    public static void modificarNota(Scanner sc, String[] nombres, double[][] notas) {
        System.out.print("Nombre del estudiante: ");
        String nombre = sc.nextLine();

        int pos = buscarPosicion(nombres, nombre);

        if (pos == -1) {
            System.out.println("Estudiante no encontrado.");
            return;
        }

        for (int j = 0; j < NUM_MATERIAS; j++) {
            System.out.println((j + 1) + ". " + MATERIAS[j]);
        }

        int materia;
        do {
            System.out.print("Nota de que materia desea cambiar (1 a " + NUM_MATERIAS + "): ");
            materia = sc.nextInt();
            if (materia < 1 || materia > NUM_MATERIAS) {
                System.out.println("Numero de materia no valido.");
            }
        } while (materia < 1 || materia > NUM_MATERIAS);

        double nuevaNota;
        do {
            System.out.print("Nueva nota (0 a 10): ");
            nuevaNota = sc.nextDouble();
            if (nuevaNota < 0 || nuevaNota > 10) {
                System.out.println("Nota no valida, intente otra vez.");
            }
        } while (nuevaNota < 0 || nuevaNota > 10);
        sc.nextLine();

        notas[pos][materia - 1] = nuevaNota;
        System.out.println("Nota modificada correctamente.");
    }


    public static void mostrarReporte(String[] nombres, double[][] notas, double[] promedios) {
        System.out.println();
        System.out.println("-------------------------------- REPORTE --------------------------------");
        System.out.printf("%-15s", "Nombre");
        for (int j = 0; j < NUM_MATERIAS; j++) {
            System.out.printf(" %6s", "M" + (j + 1));
        }
        System.out.printf(" %9s  %s%n", "Promedio", "Estado");

        for (int i = 0; i < ESTUDIANTES; i++) {
            System.out.printf("%-15s", nombres[i]);
            for (int j = 0; j < NUM_MATERIAS; j++) {
                System.out.printf(" %6.2f", notas[i][j]);
            }
            System.out.printf(" %9.2f  %s%n", promedios[i], Calculo.estado(promedios[i]));
        }

        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("Promedio general: %.2f%n", Calculo.promedioCurso(promedios));
        System.out.printf("Nota maxima: %.2f%n", Calculo.notaMaxima(notas));
        System.out.printf("Nota minima: %.2f%n", Calculo.notaMinima(notas));

        System.out.println();
        for (int j = 0; j < NUM_MATERIAS; j++) {
            System.out.println("M" + (j + 1) + " = " + MATERIAS[j]);
        }
    }


    public static void mostrarRegistroGeneral(double[][][] notas, double[][] promedios, boolean[] registrado) {
        System.out.println();
        System.out.println("------------------- REGISTRO DE TODOS LOS CURSOS -------------------");
        System.out.printf("%-10s %9s %10s %11s %8s %8s%n",
                "Curso", "Promedio", "Aprobados", "Reprobados", "Maxima", "Minima");

        double sumaGeneral = 0;
        int cursosRegistrados = 0;

        for (int c = 0; c < NUM_CURSOS; c++) {
            if (registrado[c]) {
                int aprobados = 0;
                for (int i = 0; i < ESTUDIANTES; i++) {
                    if (promedios[c][i] >= 7) {
                        aprobados = aprobados + 1;
                    }
                }
                int reprobados = ESTUDIANTES - aprobados;
                double promedioCurso = Calculo.promedioCurso(promedios[c]);

                System.out.printf("%-10s %9.2f %10d %11d %8.2f %8.2f%n",
                        "Curso " + (c + 1), promedioCurso, aprobados, reprobados,
                        Calculo.notaMaxima(notas[c]), Calculo.notaMinima(notas[c]));

                sumaGeneral = sumaGeneral + promedioCurso;
                cursosRegistrados = cursosRegistrados + 1;
            } else {
                System.out.printf("%-10s sin registrar%n", "Curso " + (c + 1));
            }
        }

        System.out.println("--------------------------------------------------------------------");
        if (cursosRegistrados > 0) {
            System.out.printf("Promedio de todos los cursos: %.2f%n", sumaGeneral / cursosRegistrados);
        } else {
            System.out.println("Todavia no hay cursos registrados.");
        }
    }
}