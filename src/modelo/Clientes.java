/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Clientes {

    // Atributos
    public int id;
    public String cedula;
    public String nombre;
    public String telefono;
    public String correo;

    // Constructor con argumentos
    public Clientes(int id, String cedula, String nombre, String telefono, String correo) {
        this.id = id;
        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Método de lógica de negocio
    public boolean validarCedula() {
        return this.cedula != null && this.cedula.length() == 10;
    }

    // Método para imprimir los datos
    @Override
    public String toString() {
        return "Cliente -> ID: " + id + " | Cédula: " + cedula + " | Nombre: " + nombre 
                + " | Tel: " + telefono + " | Correo: " + correo + " | Cédula válida: " + validarCedula();
    }
}
