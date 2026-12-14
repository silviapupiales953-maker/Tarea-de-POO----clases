/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author Dell
 */
import modelo.Articulo;
import modelo.Pedido;
import modelo.UsuarioTemu;

public class main {

    public static void main(String[] args) {
        UsuarioTemu user = new UsuarioTemu(1, "Silvia Pupiales", "ssilviapupialesgmail.com", "Ecuador");
        Articulo art = new Articulo(55, "Tv", "Electrónica", 18.50);
        Pedido ped = new Pedido(9001, user, art, "Ibarra, Imbabura","En tránsito");

        System.out.println(user);
        System.out.println("Cuenta verificada: " + user.verificarCuenta());
        System.out.println(art);
        System.out.println("Precio con 20% descuento: $" + art.aplicarDescuento(20));
        ped.actualizarEstado("Entregado");
        System.out.println(ped);
    }
}
