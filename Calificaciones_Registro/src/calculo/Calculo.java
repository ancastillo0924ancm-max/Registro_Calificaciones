package calculo;

public class Calculo {

    public static double promedioEstudiante(double[] notas) {
        if (notas.length == 0) {
            return 0;
        }
        double suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma = suma + notas[i];
        }
        return suma / notas.length;
    }

    public static double promedioCurso(double[] promedios) {
        if (promedios.length == 0) {
            return 0;
        }
        double suma = 0;
        for (int i = 0; i < promedios.length; i++) {
            suma = suma + promedios[i];
        }
        return suma / promedios.length;
    }

    public static double notaMaxima(double[][] notas) {
        double max = notas[0][0];
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[i].length; j++) {
                max = Math.max(max, notas[i][j]);
            }
        }
        return max;
    }

    public static double notaMinima(double[][] notas) {
        double min = notas[0][0];
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[i].length; j++) {
                min = Math.min(min, notas[i][j]);
            }
        }
        return min;
    }

    public static String estado(double promedio) {
        if (promedio >= 7) {
            return "APROBADO";
        } else {
            return "REPROBADO";
        }
    }
}