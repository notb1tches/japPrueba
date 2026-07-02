/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package japprueba;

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
}

