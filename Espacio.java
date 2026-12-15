import java.util.ArrayList;
import java.util.List;

public class Espacio {
    private String id;
    private String nombre;
    private TipoArea area;
    private List<PlanDeAccion> planes;

    public Espacio(String id, String nombre, TipoArea area) {
        this.id = id;
        this.nombre = nombre;
        this.area = area;
        this.planes = new ArrayList<>();
    }

    public void agregarPlan(PlanDeAccion plan) {
        if (plan != null) {
            this.planes.add(plan);
        }
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public TipoArea getArea() { return area; }
    public List<PlanDeAccion> getPlanes() { return planes; }
}
