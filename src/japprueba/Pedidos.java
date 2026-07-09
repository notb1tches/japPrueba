/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package japprueba;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
/**
 *
<<<<<<< HEAD
 * @author antoine
 */
public class Pedidos {
   public String id_pedido;
   public String fecha;
   public String estado;
   public String total;
   public String cantidad;
   
    public Pedidos InfoPedidos(String id_pedido, String fecha, String estado, String total, String cantidad){
       Pedidos ped = new Pedidos();
        ped.id_pedido = id_pedido;
        ped.fecha = fecha;
        ped.estado = estado;
        ped.total = total;
        ped.cantidad = cantidad;

       
       return ped;
       
   }
    public void delete(Connection conexion, Pedidos ped) {
        String query = "DELETE FROM pedidos WHERE id_pedido = ?";

        try {
            PreparedStatement ps = conexion.prepareStatement(query);

            ps.setInt(1, Integer.parseInt(ped.id_pedido));

            int filasEliminadas = ps.executeUpdate();

            if (filasEliminadas > 0) {
                System.out.println("Pedido eliminado correctamente");
            } else {
                System.out.println("No se encontró el pedido para eliminar");
            }

            ps.close();

        } catch (SQLException e) {
            System.err.println("Error al eliminar pedido");
            System.err.println(e.toString());
        }
    }
}

