import java.util.Date;

//Hereda de Usuario y funciona como una capa de seguridad para invitados sin cuenta.
public class ColaboradorExterno extends Usuario {
    private String tokenAcceso;
    private Date expiracionEnlace;

    public ColaboradorExterno(String id, String nombre, String email, String tokenAcceso, Date expiracionEnlace) {
        super(id, nombre, email);
        this.tokenAcceso = tokenAcceso;
        this.expiracionEnlace = expiracionEnlace;
    }

    public void actualizarEstadoTarea(Tarea tarea, EstadoSemaforo estado) {
        //Este código revisa que la fecha sea válida para cambiar el estado de la tarea,
        //en caso contrario lanza una excepción.
        if (new Date().before(this.expiracionEnlace) && tarea != null) {
            tarea.cambiarEstado(estado);
        } else {
            throw new IllegalStateException("El enlace de acceso ha expirado o la tarea no es válida.");
        }
    }

    public String getTokenAcceso() { return tokenAcceso; }
    public Date getExpiracionEnlace() { return expiracionEnlace; }
}
