import model.Estudiante;
import repository.EstudianteRepository;
import repository.IEstudianteRepository;
import service.EstudianteService;
import service.IEstudianteService;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final IEstudianteService servicio;
    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<Integer, Runnable> comandos = new LinkedHashMap<>();

    static {
        IEstudianteRepository repo = new EstudianteRepository();
        servicio = new EstudianteService(repo);

        comandos.put(1, Main::registrarEstudiante);
        comandos.put(2, Main::mostrarListado);
        comandos.put(3, Main::mostrarPromedio);
        comandos.put(4, Main::mostrarMayorNota);
        comandos.put(5, Main::mostrarAprobados);
        comandos.put(6, Main::buscarEstudiante);
    }

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            if (opcion == 0) {
                System.out.println("\nHasta luego.");
            } else {
                Runnable comando = comandos.get(opcion);
                if (comando != null) {
                    comando.run();
                } else {
                    System.out.println("  Opción inválida.\n");
                }
            }

        } while (opcion != 0);

        scanner.close();
    }

    // ── Menú ──────────────────────────────────────────────
    private static void mostrarMenu() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   GESTIÓN DE CALIFICACIONES          ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1. Registrar estudiante             ║");
        System.out.println("║  2. Mostrar listado                  ║");
        System.out.println("║  3. Calcular promedio general        ║");
        System.out.println("║  4. Estudiante con mayor nota        ║");
        System.out.println("║  5. Estudiantes aprobados (≥ 3.0)    ║");
        System.out.println("║  6. Buscar por nombre                ║");
        System.out.println("║  0. Salir                            ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    // ── Opciones ──────────────────────────────────────────
    private static void registrarEstudiante() {
        System.out.print("  Nombre: ");
        String nombre = scanner.nextLine();
        double nota = leerDouble("  Nota final (0.0 - 5.0): ");
        try {
            servicio.registrarEstudiante(nombre, nota);
            System.out.println("  Estudiante registrado.\n");
        } catch (IllegalArgumentException e) {
            System.out.println("  Error: " + e.getMessage() + "\n");
        }
    }

    private static void mostrarListado() {
        List<Estudiante> lista = servicio.obtenerTodos();
        System.out.println("\n── Listado de estudiantes ──────────────");
        if (lista.isEmpty()) {
            System.out.println("  (Sin registros)");
        } else {
            lista.forEach(e -> System.out.println("  " + e));
        }
        System.out.println();
    }

    private static void mostrarPromedio() {
        System.out.printf("%n── Promedio general: %.2f%n%n", servicio.calcularPromedio());
    }

    private static void mostrarMayorNota() {
        Optional<Estudiante> top = servicio.obtenerMayorNota();
        System.out.println("\n── Estudiante con mayor nota ───────────");
        top.ifPresentOrElse(
                e -> System.out.println("  " + e),
                ()  -> System.out.println("  (Sin registros)")
        );
        System.out.println();
    }

    private static void mostrarAprobados() {
        List<Estudiante> aprobados = servicio.obtenerAprobados();
        System.out.println("\n── Estudiantes aprobados (nota >= 3.0) ─");
        if (aprobados.isEmpty()) {
            System.out.println("  (Ninguno aún)");
        } else {
            aprobados.forEach(e -> System.out.println("  " + e));
        }
        System.out.println();
    }

    private static void buscarEstudiante() {
        System.out.print("  Nombre a buscar: ");
        String termino = scanner.nextLine();
        List<Estudiante> resultados = servicio.buscarPorNombre(termino);
        System.out.println("\n── Resultados ──────────────────────────");
        if (resultados.isEmpty()) {
            System.out.println("  No se encontraron coincidencias.");
        } else {
            resultados.forEach(e -> System.out.println("  " + e));
        }
        System.out.println();
    }

    // ── Utilidades ────────────────────────────────────────
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Ingrese un número entero válido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("  Ingrese un número válido (ej: 3.5).");
            }
        }
    }
}