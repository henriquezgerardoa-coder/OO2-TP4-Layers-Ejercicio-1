package ar.unrn.tp4.model;

public class ErrorDePersistencia extends RuntimeException {
    public ErrorDePersistencia(String message, Throwable cause) {
        super(message, cause);
    }
}

