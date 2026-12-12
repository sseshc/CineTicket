package cl.duoc.cineticket.model;

import java.time.LocalDate;
public abstract class Entrada implements Calculador {
    private String codigo;
    private String pelicula;
    private LocalDate fecha;
    private String horario;
    private String numeroAsiento;
    private String estado = "DISPONIBLE";
    private double precio;
    private Cliente cliente;

    public Entrada(String codigo, String pelicula, LocalDate fecha, String horario, String numeroAsiento, String estado, double precio, Cliente cliente) {
        if (codigo == null || !codigo.matches("(NOR|3D|VIP)-[0-9]{3}")) {
            throw new IllegalArgumentException("El formato del código no es válido.");
        }
        this.codigo = codigo;
        setPelicula(pelicula);
        setFecha(fecha);
        setHorario(horario);
        setNumeroAsiento(numeroAsiento);
        setPrecio(precio);
        setCliente(cliente);
        this.estado = "DISPONIBLE";
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede estar vacío.");
        }
        if (estado.equals("VENDIDA")) {
            setEstado("VENDIDA");
        } else if (estado.equals("UTILIZADA")) {
            setEstado("VENDIDA");
            setEstado("UTILIZADA");
        } else if (!estado.equals("DISPONIBLE")) {
            throw new IllegalArgumentException("El estado no es válido.");
        }
    }

    public String getCodigo() {
        return codigo;
    }


    public String getPelicula() {
        return pelicula;
    }

    public void setPelicula(String pelicula) {
        if (pelicula == null || pelicula.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la película no puede estar vacío.");
        }
        this.pelicula = pelicula;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede estar vacía.");
        }
        this.fecha = fecha;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        if (horario == null || horario.trim().isEmpty()) {
            throw new IllegalArgumentException("El horario no puede estar vacío.");
        }
        this.horario = horario;
    }

    public String getNumeroAsiento() {
        return numeroAsiento;
    }

    public void setNumeroAsiento(String numeroAsiento) {
        if (numeroAsiento == null || numeroAsiento.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de asiento no puede estar vacío.");
        }
        this.numeroAsiento = numeroAsiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede estar vacío.");
        }
        if (this.estado.equals("DISPONIBLE") && estado.equals("VENDIDA")) {
            this.estado = estado;
        } else if (this.estado.equals("VENDIDA") && estado.equals("UTILIZADA")) {
            this.estado = estado;
        } else {
            throw new IllegalArgumentException("No se puede realizar ese cambio de estado.");
        }

    }

    public double getPrecio() {
        return precio;
    }
    public double getPrecioCalculado() {
        return calcularPrecio();
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        this.precio = precio;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public String getNombreCliente() {
        return cliente.getNombre();
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Debe seleccionar un cliente.");
        }
        this.cliente = cliente;
    }
    public String getSector() {
        return null;
    }

    public String getFila() {
        return null;
    }

    public String getTipoProyeccion() {
        return null;
    }

    public boolean isLentesIncluidos() {
        return false;
    }

    public String getCategoriaAsiento() {
        return null;
    }

    public String getBeneficioIncluido() {
        return null;
    }
    public abstract String getTipo();

}