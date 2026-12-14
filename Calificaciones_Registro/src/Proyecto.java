import java.util.Scanner;
import menu.Menu;

public class Proyecto {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Datos de los cursos: cada curso tiene sus estudiantes, notas y promedios
        String[][] nombres = new String[Menu.NUM_CURSOS][Menu.ESTUDIANTES];
        double[][][] notas = new double[Menu.NUM_CURSOS][Menu.ESTUDIANTES][Menu.NUM_MATERIAS];
        double[][] promedios = new double[Menu.NUM_CURSOS][Menu.ESTUDIANTES];
        boolean[] registrado = new boolean[Menu.NUM_CURSOS];

        int curso = Menu.elegirCurso(scanner) - 1;   // posicion del curso (0 a 7)
        int opcion;

        do {
            Menu.mostrarMenu(curso + 1);
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    Menu.registrarDatos(scanner, nombres[curso], notas[curso]);
                    Menu.calcularPromedios(notas[curso], promedios[curso]);
                    registrado[curso] = true;
                    break;
                case 2:
                    if (registrado[curso]) {
                        Menu.consultarCalificaciones(nombres[curso], notas[curso]);
                    } else {
                        System.out.println("Primero registre los datos de este curso (opcion 1).");
                    }
                    break;
                case 3:
                    if (registrado[curso]) {
                        Menu.buscarEstudiante(scanner, nombres[curso], promedios[curso]);
                    } else {
                        System.out.println("Primero registre los datos de este curso (opcion 1).");
                    }
                    break;
                case 4:
                    if (registrado[curso]) {
                        Menu.modificarNota(scanner, nombres[curso], notas[curso]);
                        Menu.calcularPromedios(notas[curso], promedios[curso]);
                    } else {
                        System.out.println("Primero registre los datos de este curso (opcion 1).");
                    }
                    break;
                case 5:
                    if (registrado[curso]) {
                        Menu.mostrarReporte(nombres[curso], notas[curso], promedios[curso]);
                    } else {
                        System.out.println("Primero registre los datos de este curso (opcion 1).");
                    }
                    break;
                case 6:
                    curso = Menu.elegirCurso(scanner) - 1;
                    break;
                case 7:
                    Menu.mostrarRegistroGeneral(notas, promedios, registrado);
                    break;
                case 8:
                    Menu.mostrarRegistroGeneral(notas, promedios, registrado);
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        } while (opcion != 8);

        scanner.close();
    }
}