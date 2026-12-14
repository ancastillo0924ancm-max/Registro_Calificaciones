package Validacion;

public class validacion {

    public static boolean notaValida(double nota) {
        if (nota >= 0 && nota <= 10) {
            return true;
        } else {
            return false;
        }
    }
}
