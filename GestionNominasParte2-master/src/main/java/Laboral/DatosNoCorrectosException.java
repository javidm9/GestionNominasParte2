package Laboral;

public class DatosNoCorrectosException extends RuntimeException {
    public DatosNoCorrectosException() {
        super("Los datos introducidos no son correctos.");
    }
}

