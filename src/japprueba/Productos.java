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
       

public class Productos {
    public String marca;
    public String precio;
    public  String tamaño;
    public  String color;
    public  String nombre;
    
    public Productos InfoProductos(String marca,String precio,String tamaño,String color,String nombre){
       Productos pro= new Productos();
       pro.marca=marca;
       pro.precio=precio;
       pro.tamaño=tamaño;
       pro.color=color;
       pro.nombre=nombre;
       
       
       
       return pro;
    
    
    }
     public void update(Connection conexion, Productos pro) {
        String query = "UPDATE productos SET marca = ?, precio = ?, tamano = ?, color = ? WHERE nombre = ?";

        try {
            PreparedStatement ps = conexion.prepareStatement(query);

            ps.setString(1, pro.marca);
            ps.setDouble(2, Double.parseDouble(pro.precio));
            ps.setString(3, pro.tamaño);
            ps.setString(4, pro.color);
            ps.setString(5, pro.nombre);

            int filasActualizadas = ps.executeUpdate();

            if (filasActualizadas > 0) {
                System.out.println("Producto actualizado correctamente");
            } else {
                System.out.println("No se encontró el producto para actualizar");
            }

            ps.close();

        } catch (SQLException e) {
            System.err.println("Error al actualizar producto");
            System.err.println(e.toString());
        }
    }
}
