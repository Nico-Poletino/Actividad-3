import java.util.ArrayList;
import java.util.List;

public class Curso {
    private String nombre;
    private List<Estudiante> listaDeEstudiantes;
    
    public Curso(String nombre) {
        this.nombre = nombre;
        this.listaDeEstudiantes = new ArrayList<>();
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public List<Estudiante> getListaDeEstudiantes() {
        return listaDeEstudiantes;
    }
    
    public void agregarEstudiante(Estudiante estudiante) {
        this.listaDeEstudiantes.add(estudiante);
    }
    
    public void removerEstudiante(Estudiante estudiante) {
        this.listaDeEstudiantes.remove(estudiante);
    }
    
    public int getCantidadEstudiantes() {
        return this.listaDeEstudiantes.size();
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Curso: ").append(nombre).append("\n");
        sb.append("Cantidad de alumnos: ").append(getCantidadEstudiantes()).append("\n");
        sb.append("Lista de estudiantes:\n");
        
        if (listaDeEstudiantes.isEmpty()) {
            sb.append("  - No hay estudiantes inscritos\n");
        } else {
            for (int i = 0; i < listaDeEstudiantes.size(); i++) {
                sb.append("  ").append(i + 1).append(": ").append(listaDeEstudiantes.get(i)).append("\n");
            }
        }
        
        return sb.toString();
    }
}
