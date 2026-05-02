package service;

import model.Estudiante;
import java.util.List;
import java.util.Optional;

// I - Interface Segregation: cada método es una operación de negocio independiente
public interface IEstudianteService {
    void registrarEstudiante(String nombre, double nota);
    List<Estudiante> obtenerTodos();
    double calcularPromedio();
    Optional<Estudiante> obtenerMayorNota();
    List<Estudiante> obtenerAprobados();
    List<Estudiante> buscarPorNombre(String termino);
}