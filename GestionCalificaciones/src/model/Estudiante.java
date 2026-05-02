package model;

// S - Single Responsibility: solo representa los datos de un estudiante
public class Estudiante {

    private final String nombre;
    private final double nota;
    private static final double NOTA_MINIMA_APROBACION = 3.0;

    public Estudiante(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    public String getNombre() { return nombre; }
    public double getNota()   { return nota; }

    public boolean isAprobado() {
        return nota >= NOTA_MINIMA_APROBACION;
    }

    @Override
    public String toString() {
        return String.format("%-25s | Nota: %.1f | %s",
                nombre, nota, isAprobado() ? "APROBADO" : "REPROBADO");
    }
}