/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author Dell
 */


import modelo.Alumno;
import modelo.materia;
import modelo.Matricula;

/**
 *
 * @author Dell
 */
public class main {

    public static void main(String[] args) {
        Alumno alu = new Alumno(1, "Silvia Pupiales", "1004166953", "ssilviapupiales@gmail.com");
        materia mat = new materia("DS-301", "Programación Orientada a Objetos", 4, 25.0);
        System.out.println(alu);
        System.out.println("Cédula válida: " + alu.validarCedula());
        System.out.println(mat);

}
}
