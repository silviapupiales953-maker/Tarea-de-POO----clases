/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class materia{
    private String codigo;
    private String nombre;
    private int creditos;
    private double costoPorCredito;

    public materia(String codigo, String nombre, int creditos, double costoPorCredito) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.costoPorCredito = costoPorCredito;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public double getCostoPorCredito() {
        return costoPorCredito;
    }

    public double calcularCostoMateria() {
        return this.creditos * this.costoPorCredito;
    }

    @Override
    public String toString() {
        return "--- MATERIA INSTITUTO ---\n"
                + "Código: " + codigo + "\n"
                + "Nombre: " + nombre + "\n"
                + "Créditos: " + creditos + "\n"
                + "Costo por crédito: $" + costoPorCredito;
    }
}
