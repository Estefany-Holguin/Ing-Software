package validator;

// S - Single Responsibility: solo valida entradas del usuario
public class EstudianteValidator {

    private EstudianteValidator() {}

    public static void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
    }

    public static void validarNota(double nota) {
        if (nota < 0.0 || nota > 5.0) {
            throw new IllegalArgumentException(
                    "La nota debe estar entre 0.0 y 5.0. Valor recibido: " + nota);
        }
    }
}