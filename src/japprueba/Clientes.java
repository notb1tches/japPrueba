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
public class Clientes {
   public String nombre;
   public String numTel;
   public String direccion;
   public String email;
   public String id;
   public Connection conexion;
   
   public void eliminar() {
        String sql = "delete from clientes where id_cliente=?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                ps.setInt(1,Integer.parseInt(this.id));
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
   public Clientes (){
   }
   public Clientes (Connection conexion){
       this.conexion= conexion;
   }  
   public Clientes InfoClientes(String nombre, String numTel, String direccion, String email, String id){
       Clientes cli = new Clientes();
        cli.direccion = direccion;
        cli.email = email;
        cli.id = id;
        cli.nombre = nombre;
        cli.numTel = numTel;
        return cli;
       
   }
}

