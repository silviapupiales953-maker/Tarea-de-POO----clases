/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */

public class Factura {

    // Atributos
    public int id;
    public String nombre;
    public double precio;
    public double stock; // Representa la cantidad comprada

    // Constructor con argumentos
    public Factura(int id, String nombre, double precio, double stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Métodos de lógica de negocio
    public double calcularSubtotal() {
        return this.precio * this.stock;
    }

    // Método para imprimir los datos
    @Override
    public String toString() {
        return "Factura #" + id + " | Producto: " + nombre + " | Precio Unit: $" + precio 
                + " | Cantidad: " + stock + " | Subtotal a pagar: $" + String.format("%.2f", calcularSubtotal());
    }
}
    