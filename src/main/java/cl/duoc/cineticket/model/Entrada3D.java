package cl.duoc.cineticket.model;

import java.time.LocalDate;
public class Entrada3D extends Entrada implements Calculador {
    private String tipoProyeccion;
    private boolean lentesIncluidos;
    public Entrada3D(String codigo, String pelicula, LocalDate fecha, String horario, String numeroAsiento, String estado, double precio, String tipoProyeccion, boolean lentesIncluidos, Cliente cliente) {
        super(codigo, pelicula, fecha, horario, numeroAsiento, estado, precio, cliente);
        setTipoProyeccion(tipoProyeccion);
        setLentesIncluidos(lentesIncluidos);
    }
    @Override
    public String getTipoProyeccion() {
        return tipoProyeccion;
    }

    public void setTipoProyeccion(String tipoProyeccion) {
        if (tipoProyeccion == null || tipoProyeccion.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de proyección no puede estar vacío.");
        }
        this.tipoProyeccion = tipoProyeccion;
    }
    @Override
    public boolean isLentesIncluidos() {
        return lentesIncluidos;
    }

    public void setLentesIncluidos(boolean lentesIncluidos) {
        this.lentesIncluidos = lentesIncluidos;
    }
    @Override
    public double calcularPrecio() {
        return getPrecio() + 6500;
    }
    @Override
    public String getTipo() {
        return "3D";
    }
}