/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Pedido {
    private final int idPedido;
    private UsuarioTemu usuario;
    private Articulo articulo;
    private String direccionEnvio;
    private String estado;

    public Pedido(int idPedido, UsuarioTemu usuario, Articulo articulo, String direccionEnvio, String estado) {
        this.idPedido = idPedido;
        this.usuario = usuario;
        this.articulo = articulo;
        this.direccionEnvio = direccionEnvio;
        this.estado = estado;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public UsuarioTemu getUsuario() {
        return usuario;
    }

    public Articulo getArticulo() {
        return articulo;
    }

    public String getDireccionEnvio() {
        return direccionEnvio;
    }

    public String getEstado() {
        return estado;
    }

    public void actualizarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    @Override
    public String toString() {
        return "--- PEDIDO TEMU ---\n"
                + "ID Pedido: " + idPedido + "\n"
                + "Comprador: " + usuario.getNombre() + "\n"
                + "Artículo: " + articulo.getDescripcion() + "\n"
                + "Dirección: " + direccionEnvio + "\n"
                + "Estado: " + estado;
    }
}