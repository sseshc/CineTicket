package cl.duoc.cineticket.model;

import java.time.LocalDate;

public class EntradaNormal extends Entrada implements Calculador {
    private String sector;
    private String fila;
    public EntradaNormal(String codigo, String pelicula, LocalDate fecha, String horario, String numeroAsiento, String estado, double precio, String sector, String fila,Cliente cliente) {
        super(codigo, pelicula, fecha, horario, numeroAsiento, estado, precio, cliente);
        setSector(sector);
        setFila(fila);
    }

    @Override
    public String getSector() {
        return sector;
    }



    public void setSector(String sector) {
        if (sector == null || sector.trim().isEmpty()) {
            throw new IllegalArgumentException("El sector no puede estar vacío.");
        }
        this.sector = sector;
    }

    @Override
    public String getFila() {
        return fila;
    }

    public void setFila(String fila) {
        if (fila == null || fila.trim().isEmpty()) {
            throw new IllegalArgumentException("La fila no puede estar vacía.");
        }
        this.fila = fila;
    }
    @Override
    public double calcularPrecio() {
        return getPrecio() + 6500;
    }
    @Override
    public String getTipo() {
        return "NORMAL";
    }
}