/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Articulo {
    private int idArticulo;
    private String descripcion;
    private String categoria;
    private double precio;

    public Articulo(int idArticulo, String descripcion, String categoria, double precio) {
        this.idArticulo = idArticulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.precio = precio;
    }

    public int getIdArticulo() {
        return idArticulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public double aplicarDescuento(double porcentaje) {
        return precio - (precio * porcentaje / 100.0);
    }

    @Override
    public String toString() {
        return "--- ARTÍCULO TEMU ---\n"
                + "ID: " + idArticulo + "\n"
                + "Descripción: " + descripcion + "\n"
                + "Categoría: " + categoria + "\n"
                + "Precio normal: $" + precio;
    }
}