/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package japprueba;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *  
<<<<<<< HEAD
 * @author antoine
 */
   
public class Productos {
    public String marca;
    public String precio;
    public  String tamaño;
    public  String color;
    public  String nombre;
    
     public Connection conexion;
     public void modificar() {
        String sql = "update productos set precio=?, tamaño=?, color=? where marca=? and nombre=?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setDouble(1, Double.parseDouble(this.precio));
            ps.setString(2, this.tamaño);
            ps.setString(3, this.color);
            ps.setString(4, this.marca);
            ps.setString(5, this.nombre);
            ps.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
     public Productos (){
   }
   public Productos(Connection conexion){
       this.conexion= conexion;
   }
    public Productos InfoProductos(String marca,String precio,String tamaño,String color,String nombre){
       Productos pro= new Productos();
       pro.marca=marca;
       pro.precio=precio;
       pro.tamaño=tamaño;
       pro.color=color;
       pro.nombre=nombre;
       return pro;
    
    
    }
}
