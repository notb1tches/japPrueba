/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package japprueba;
import java.sql.Connection;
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
   public Connection conexion;
   public void insertar (){
       String sql = "inser into pedidos(fecha, estado, total , cantidad) values (?,?,?,?,?";
       try (PreparedStatement ps = conexion.prepareStatement(sql)){
           ps.setString(1, this.id_pedido);
           ps.setString(2, this.fecha);
           ps.setString(3, this.estado);
           ps.setString(4, this.total);
           ps.setString(5, this.cantidad);
     
       }catch( SQLException e){
           e.printStackTrace(); } 
    }
    public Pedidos (){
   }
   public Pedidos (Connection conexion){
       this.conexion= conexion;
   }
    public Pedidos InfoPedidos(String id_pedido, String fecha, String estado, String total, String cantidad){
       Pedidos ped = new Pedidos();
        ped.id_pedido = id_pedido;
        ped.fecha = fecha;
        ped.estado = estado;
        ped.total = total;
        ped.cantidad = cantidad;
       return ped;
       
   }
}

