package cl.duoc.cineticket.model;

import java.time.LocalDate;

public class EntradaVIP extends Entrada implements Calculador {
    private String categoriaAsiento;
    private String beneficioIncluido;

    public EntradaVIP(String codigo, String pelicula, LocalDate fecha, String horario, String numeroAsiento, String estado, double precio, String categoriaAsiento, String beneficioIncluido, Cliente cliente) {
        super(codigo, pelicula, fecha, horario, numeroAsiento, estado, precio, cliente);
        setCategoriaAsiento(categoriaAsiento);
        setBeneficioIncluido(beneficioIncluido);
    }
    @Override
    public String getCategoriaAsiento() {
        return categoriaAsiento;
    }

    public void setCategoriaAsiento(String categoriaAsiento) {
        if (categoriaAsiento == null || categoriaAsiento.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoría del asiento no puede estar vacía.");
        }
        this.categoriaAsiento = categoriaAsiento;
    }
    @Override
    public String getBeneficioIncluido() {
        return beneficioIncluido;
    }

    public void setBeneficioIncluido(String beneficioIncluido) {
        if (beneficioIncluido == null || beneficioIncluido.trim().isEmpty()) {
            throw new IllegalArgumentException("El beneficio no puede estar vacío.");
        }
        this.beneficioIncluido = beneficioIncluido;
    }
    @Override
    public double calcularPrecio() {
        return getPrecio() + 10000;
    }
    @Override
    public String getTipo() {
        return "VIP";
    }
}