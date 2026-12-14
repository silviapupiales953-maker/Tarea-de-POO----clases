/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class UsuarioTemu {
    private int idUsuario;
    private String nombre;
    private String correo;
    private String pais;

    public UsuarioTemu(int idUsuario, String nombre, String correo, String pais) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.pais = pais;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getPais() {
        return pais;
    }

    public boolean verificarCuenta() {
        return correo != null && correo.contains("@");
    }

    @Override
    public String toString() {
        return "--- USUARIO TEMU ---\n"
                + "ID: " + idUsuario + "\n"
                + "Nombre: " + nombre + "\n"
                + "Correo: " + correo + "\n"
                + "País: " + pais;
    }
}