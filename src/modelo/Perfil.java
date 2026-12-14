/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Perfil {
    private int idPerfil;
    private String nombrePerfil;
    private String idioma;
    private boolean esInfantil;

    public Perfil(int idPerfil, String nombrePerfil, String idioma, boolean esInfantil) {
        this.idPerfil = idPerfil;
        this.nombrePerfil = nombrePerfil;
        this.idioma = idioma;
        this.esInfantil = esInfantil;
    }

    public int getIdPerfil() {
        return idPerfil;
    }

    public String getNombrePerfil() {
        return nombrePerfil;
    }

    public String getIdioma() {
        return idioma;
    }

    public boolean isEsInfantil() {
        return esInfantil;
    }

    public void cambiarIdioma(String nuevoIdioma) {
        this.idioma = nuevoIdioma;
    }

    @Override
    public String toString() {
        return "--- PERFIL NETFLIX ---\n"
                + "ID Perfil: " + idPerfil + "\n"
                + "Nombre: " + nombrePerfil + "\n"
                + "Idioma: " + idioma + "\n"
                + "Infantil: " + (esInfantil ? "Sí" : "No");
    }
}