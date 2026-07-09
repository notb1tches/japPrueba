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
public class Clientes {
   public String nombre;
   public String numTel;
   public String direccion;
   public String email;
   public String id;
   
   public Clientes InfoClientes(String nombre, String numTel, String direccion, String email, String id){
       Clientes cli = new Clientes();
        cli.direccion = direccion;
        cli.email = email;
        cli.id = id;
        cli.nombre = nombre;
        cli.numTel = numTel;

       
       return cli;
       
   }
   public void insert(Connection conexion, Clientes cli) {
        String query = "INSERT INTO clientes(id, nombre, numtel, direccion, email) VALUES (?, ?, ?, ?, ?)";

        try {
            PreparedStatement ps = conexion.prepareStatement(query);

            ps.setInt(1, Integer.parseInt(cli.id));
            ps.setString(2, cli.nombre);
            ps.setString(3, cli.numTel);
            ps.setString(4, cli.direccion);
            ps.setString(5, cli.email);

            int filasInsertadas = ps.executeUpdate();

            if (filasInsertadas > 0) {
                System.out.println("Cliente insertado correctamente");
            } else {
                System.out.println("No se insertó el cliente");
            }

            ps.close();

        } catch (SQLException e) {
            System.err.println("Error al insertar cliente");
            System.err.println(e.toString());
        }
    }
}


