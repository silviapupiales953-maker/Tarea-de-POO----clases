/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Matricula {
    private int idMatricula;
    private Alumno alumno;
     private String periodo;
    private String estado;

    public Matricula(int idMatricula, Alumno alumno,String periodo, String estado) {
        this.idMatricula = idMatricula;
        this.alumno = alumno;
        this.periodo = periodo;
        this.estado = estado;
    }

    public int getIdMatricula() {
        return idMatricula;
    }

    public Alumno getAlumno() {
        return alumno;
    }

 
    public String getPeriodo() {
        return periodo;
    }

    public String getEstado() {
        return estado;
    }

    public void actualizarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    @Override
    public String toString() {
        return "--- MATRÍCULA INSTITUTO ---\n"
                + "Nro Matrícula: " + idMatricula + "\n"
                + "Alumno: " + alumno.getNombres() + "\n"
                + "Período: " + periodo + "\n"
                + "Estado: " + estado;
    }
}