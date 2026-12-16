import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Usuario {
    private String id;
    private String nombre;
    private String email;
    private List<Espacio> espacios;
    private List<IdeaRapida> ideasCapturadas;

    public Usuario(String id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.espacios = new ArrayList<>();
        this.ideasCapturadas = new ArrayList<>();
    }

    //Utilizo el UUID para que el ID sea único en cada una de estas nuevas
    //instancias que serán creadas sin la intervención del usuario.
    public Espacio crearEspacio(String nombre, TipoArea area) {
        Espacio nuevoEspacio = new Espacio(UUID.randomUUID().toString(), nombre, area);
        this.espacios.add(nuevoEspacio);
        return nuevoEspacio;
    }

    public IdeaRapida capturarIdeaRapida(String texto) {
        IdeaRapida idea = new IdeaRapida(UUID.randomUUID().toString(), texto);
        this.ideasCapturadas.add(idea);
        return idea;
    }
    
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public List<Espacio> getEspacios() { return espacios; }
    public List<IdeaRapida> getIdeasCapturadas() { return ideasCapturadas; }
}
