/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Reproduccion {
    private int idReproduccion;
    private Perfil perfil;
    private String titulo;
    private int duracionMinutos;
    private int minutoActual;

    public Reproduccion(int idReproduccion, Perfil perfil, String titulo, int duracionMinutos, int minutoActual) {
        this.idReproduccion = idReproduccion;
        this.perfil = perfil;
        this.titulo = titulo;
        this.duracionMinutos = duracionMinutos;
        this.minutoActual = minutoActual;
    }

    public int getIdReproduccion() {
        return idReproduccion;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public int getMinutoActual() {
        return minutoActual;
    }

    public int minutosRestantes() {
        int restantes = this.duracionMinutos - this.minutoActual;
        return restantes > 0 ? restantes : 0;
    }

    @Override
    public String toString() {
        return "--- REPRODUCCIÓN NETFLIX ---\n"
                + "ID: " + idReproduccion + "\n"
                + "Perfil: " + perfil.getNombrePerfil() + "\n"
                + "Título: " + titulo + "\n"
                + "Progreso: " + minutoActual + "/" + duracionMinutos + " min\n"
                + "Minutos restantes: " + minutosRestantes();
    }
}