package cl.duoc.cineticket.model;
public class Cliente {
    private String rut;
    private String nombre;
    private String correo;
    public Cliente(String rut, String nombre, String correo) {
        setRut(rut);
        setNombre(nombre);
        setCorreo(correo);
    }
    public String getRut() {
        return rut;
    }
    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT no puede estar vacío.");
        }
        this.rut = rut;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        if (correo == null || !correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("El correo no tiene un formato válido.");
        }
        this.correo = correo;
    }
}