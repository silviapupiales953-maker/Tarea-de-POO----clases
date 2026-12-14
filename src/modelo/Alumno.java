/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Alumno {
        private int idAlumno;
    private String nombres;
    private String cedula;
    private String correo;

    public Alumno(int idAlumno, String nombres, String cedula, String correo) {
        this.idAlumno = idAlumno;
        this.nombres = nombres;
        this.cedula = cedula;
        this.correo = correo;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public String getNombres() {
        return nombres;
    }

    public String getCedula() {
        return cedula;
    }

    public String getCorreo() {
        return correo;
    }

    public boolean validarCedula() {
        return cedula != null && cedula.length() == 10;
    }

    @Override
    public String toString() {
        return "--- ALUMNO INSTITUTO ---\n"
                + "ID: " + idAlumno + "\n"
                + "Nombres: " + nombres + "\n"
                + "Cédula: " + cedula + "\n"
                + "Correo: " + correo;
    }
}
