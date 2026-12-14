/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author Dell
 */
import modelo.Clientes;
import modelo.Factura;
import modelo.Productos;

/**
 *
 * @author Dell
 */

import modelo.Clientes;
import modelo.Factura;
import modelo.Productos;

public class tuti {

    public static void main(String[] args) {
        // 1. Arreglo de Productos
        Productos[] listaProductos = new Productos[3];
        listaProductos[0] = new Productos(1, "Atún Real", 1.50, 10);
        listaProductos[1] = new Productos(2, "Leche Entera 1L", 0.95, 25);
        listaProductos[2] = new Productos(3, "Arroz 2kg", 2.40, 15);

        System.out.println("=== LISTA DE PRODUCTOS ===");
        for (int i = 0; i < listaProductos.length; i++) {
            System.out.println(listaProductos[i]);
            System.out.println("   -> Valor en bodega: $" + String.format("%.2f", listaProductos[i].calcularValorInventario()));
        }

        // 2. Arreglo de Clientes
        Clientes[] listaClientes = new Clientes[2];
        listaClientes[0] = new Clientes(10, "1004166953", "Silvia Pupiales", "0967532506", "ssilviapupiales@gmail.com");
        listaClientes[1] = new Clientes(11, "1050437084", "Ronal Cupichamba", "0983741852", "ronal@gmail.com");

        System.out.println("\n=== LISTA DE CLIENTES ===");
        for (int i = 0; i < listaClientes.length; i++) {
            System.out.println(listaClientes[i]);
        }

        // 3. Arreglo de Facturas
        Factura[] listaFacturas = new Factura[2];
        listaFacturas[0] = new Factura(1001, "Atún Real", 1.50, 4);
        listaFacturas[1] = new Factura(1002, "Leche Entera 1L", 0.95, 6);

        System.out.println("\n=== LISTA DE FACTURAS ===");
        for (int i = 0; i < listaFacturas.length; i++) {
            System.out.println(listaFacturas[i]);
        }
    }
}
