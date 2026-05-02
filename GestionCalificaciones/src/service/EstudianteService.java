package service;

import model.Estudiante;
import repository.IEstudianteRepository;
import validator.EstudianteValidator;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// S - Single Responsibility: lógica de negocio pura
// D - Dependency Inversion: depende de la abstracción IEstudianteRepository
public class EstudianteService implements IEstudianteService {

    private final IEstudianteRepository repositorio;

    public EstudianteService(IEstudianteRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void registrarEstudiante(String nombre, double nota) {
        EstudianteValidator.validarNombre(nombre);
        EstudianteValidator.validarNota(nota);
        repositorio.agregar(new Estudiante(nombre.trim(), nota));
    }

    @Override
    public List<Estudiante> obtenerTodos() {
        return repositorio.obtenerTodos();
    }

    @Override
    public double calcularPromedio() {
        List<Estudiante> lista = repositorio.obtenerTodos();
        if (lista.isEmpty()) return 0.0;
        return lista.stream()
                .mapToDouble(Estudiante::getNota)
                .average()
                .orElse(0.0);
    }

    @Override
    public Optional<Estudiante> obtenerMayorNota() {
        return repositorio.obtenerTodos().stream()
                .max(Comparator.comparingDouble(Estudiante::getNota));
    }

    @Override
    public List<Estudiante> obtenerAprobados() {
        return repositorio.obtenerTodos().stream()
                .filter(Estudiante::isAprobado)
                .collect(Collectors.toList());
    }

    @Override
    public List<Estudiante> buscarPorNombre(String termino) {
        String t = termino.trim().toLowerCase();
        return repositorio.obtenerTodos().stream()
                .filter(e -> e.getNombre().toLowerCase().contains(t))
                .collect(Collectors.toList());
    }
}