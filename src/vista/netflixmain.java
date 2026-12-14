/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author Dell
 */
import modelo.Perfil;
import modelo.PlanSuscripcion;
import modelo.Reproduccion;

public class netflixmain {

    public static void main(String[] args) {
        PlanSuscripcion plan = new PlanSuscripcion(3, "Estándar con anuncios", "1060p Full HD", 2, 5.60);
        Perfil perfil = new Perfil(1, "Silvia", "Español", false);
        Reproduccion rep = new Reproduccion(504, perfil, "Dark - Temporada 1, Ep. 1", 52, 34);

        System.out.println(plan);
        System.out.println("Costo semestral: $" + plan.calcularCostoSemestral());
        System.out.println(perfil);
        perfil.cambiarIdioma("Español (Latinoamérica)");
        System.out.println(rep);
    }
}