/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package japprueba;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.Date;
/**
 *
 * @author 
 */
public class JapPrueba {

    public static Productos objProductos;
    public static Clientes objClientes;
    public static Pedidos objPedidos;
    public static JapPrueba objapPrueba;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String url="jdbc:postgresql://localhost:5432/japPrueba";
         String usuario="postgres";
         String password="Jessica.25s.";
         Connection conexion = null;
       
       try {
            conexion=DriverManager.getConnection(url,usuario, password);
             System.out.println("CONEXION CORRECTA\n"); 
          }catch (Exception e ){
               System.out.print(" ERROR: "+ e.getMessage());  
            }
      
       objProductos = new Productos (conexion);
       objClientes = new Clientes(conexion);
       objPedidos = new Pedidos(conexion);
       objapPrueba= new JapPrueba();
        
       //PEDIDO "INSERTAR"
       objPedidos.id_pedido = "20";
       objPedidos.fecha = "25-05-2026";
       objPedidos.estado ="bueno";
       objPedidos.total = "400";
       objPedidos.cantidad = "2";
       objPedidos.insertar();
       System.out.println("PEDIDO INSERTADO");
       
      //CLIENTES "ELIMINAR"
       objClientes.id ="2";
       objClientes.eliminar();
       System.out.println("CLIENTE ELIMINADO");
       
       
       //PRODUCTOS "MODIFICAR"
       objProductos.marca = "nike";
       objProductos.precio = "4000";
       objProductos.tamaño ="mediano";
       objProductos.color = "gris";
       objProductos.nombre = "tenis";
       objProductos.modificar();
       System.out.println("PRODUCTO MODIFICADO");
       
     
       
       
     //*objProductos = new Productos();
     //objClientes = new Clientes();
     //objPedidos = new Pedidos();
        
    
     //Clientes cli=objClientes.InfoClientes("jessi","3318869601","cuauhtemoc 43 A","jessicaramos8354@gmail.com","2");
      //System.out.println(cli.nombre + " " + cli.direccion + " " + cli.email + " " + cli.id + " " + cli.numTel);
     //objClientes.InfoClientes("Antoine","3329281630","camino viejo a santa cruz 7","antoinesester@gmail.com","2");
      //System.out.println(cli.nombre + " " + cli.direccion + " " + cli.email + " " + cli.id+ " " + cli.numTel);
        
     //Pedidos ped = objPedidos.InfoPedidos("01223","02/06/2026","En camino","600 pesos ","2 pares");
      //System.out.println(ped.id_pedido + " " + ped.fecha + " " + ped.estado + " " + ped.total+ " " + ped.cantidad);
     
    // Productos pro=objProductos.InfoProductos("adidas" , "5,000","grande","negros", "tenis");
      //System.out.println(pro.marca + " " + pro.precio + " " + pro.tamaño + " " + pro.color + " " + pro.nombre);
     
      //Pedidos pe=objPedidos.InfoPedidos("51" , "18/07/2026", "normal", "2,000", "5");
      //System.out.println(pe.id_pedido + " " + pe.fecha + " " + pe.estado + " " + pe.total + " " + pe.cantidad);
    
      
      
      
      
    }
}     
    
   


    
    
 
    
    

