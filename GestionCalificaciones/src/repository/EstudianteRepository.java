package repository;

import model.Estudiante;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// S - Single Responsibility: solo gestiona la colección en memoria
// O - Open/Closed: se puede extender (p.ej. BD) sin modificar esta clase
public class EstudianteRepository implements IEstudianteRepository {

    private final List<Estudiante> lista = new ArrayList<>();

    @Override
    public void agregar(Estudiante estudiante) {
        lista.add(estudiante);
    }

    @Override
    public List<Estudiante> obtenerTodos() {
        return Collections.unmodifiableList(lista);
    }
}