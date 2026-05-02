package repository;

import model.Estudiante;
import java.util.List;

// I - Interface Segregation: contrato mínimo para el repositorio
// D - Dependency Inversion: las capas superiores dependen de esta abstracción
public interface IEstudianteRepository {
    void agregar(Estudiante estudiante);
    List<Estudiante> obtenerTodos();
}