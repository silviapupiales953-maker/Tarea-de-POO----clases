/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
/// TAREA  IDENTIFICAR LAS CLASE PASAR CON ATRIBUTOS AL METODO DEL IDE
    // TUTI 
    
     //  Atributos

public class Productos {

    // Atributos
    public int id;
    public String nombre;
    public double precio;
    public double stock;

    // Constructor con argumentos
    public Productos(int id, String nombre, double precio, double stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Métodos de lógica de negocio
    public double calcularValorInventario() {
        return this.precio * this.stock;
    }

    public void descontarStock(double cantidad) {
        if (cantidad <= this.stock) {
            this.stock -= cantidad;
        } else {
            System.out.println("Stock insuficiente para " + this.nombre);
        }
    }

    // Método para imprimir los datos
    @Override
    public String toString() {
        return "Producto -> ID: " + id + " | Nombre: " + nombre + " | Precio: $" + precio + " | Stock: " + stock;
    }
}

        
    

