import java.util.Date;
import java.util.UUID;

public class IdeaRapida {
    private String id;
    private String contenido;

    public IdeaRapida(String id, String contenido) {
        this.id = id;
        this.contenido = contenido;
    }

    public Tarea convertirATarea(PlanDeAccion plan) {
        Tarea nuevaTarea = new Tarea(UUID.randomUUID().toString(), this.contenido, new Date());
        if (plan != null) {
            plan.agregarTarea(nuevaTarea);
        }
        return nuevaTarea;
    }

    public String getId() { return id; }
    public String getContenido() { return contenido; }
}
