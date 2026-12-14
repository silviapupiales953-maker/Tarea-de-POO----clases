/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class PlanSuscripcion {
    private int idPlan;
    private String nombrePlan;
    private String resolucion;
    private int maxPerfiles;
    private double precioMensual;

    public PlanSuscripcion(int idPlan, String nombrePlan, String resolucion, int maxPerfiles, double precioMensual) {
        this.idPlan = idPlan;
        this.nombrePlan = nombrePlan;
        this.resolucion = resolucion;
        this.maxPerfiles = maxPerfiles;
        this.precioMensual = precioMensual;
    }

    public int getIdPlan() {
        return idPlan;
    }

    public String getNombrePlan() {
        return nombrePlan;
    }

    public String getResolucion() {
        return resolucion;
    }

    public int getMaxPerfiles() {
        return maxPerfiles;
    }

    public double getPrecioMensual() {
        return precioMensual;
    }

    public double calcularCostoSemestral() {
        return this.precioMensual * 6;
    }

    @Override
    public String toString() {
        return "--- PLAN NETFLIX ---\n"
                + "ID Plan: " + idPlan + "\n"
                + "Plan: " + nombrePlan + "\n"
                + "Resolución: " + resolucion + "\n"
                + "Máx. perfiles: " + maxPerfiles + "\n"
                + "Precio mensual: $" + precioMensual;
    }
}