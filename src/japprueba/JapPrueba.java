/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package japprueba;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author 
 */
public class JapPrueba {


   
    public static Productos objProductos;
    public static Clientes objClientes;
    public static Pedidos objPedidos;
   public static void ejecutarFunciones(Connection conexion, Clientes cli, Pedidos ped, Productos pro) {
        objClientes.insert(conexion, cli);
        objPedidos.delete(conexion, ped);
        objProductos.update(conexion, pro);
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         String url="jdbc:postgresql://localhost:5432/japPrueba";
       String usuario="postgres";
       String password="Wildflower86";
       Connection objConnection = null;
       try{
           objConnection =DriverManager.getConnection(url,usuario,password);
           if(objConnection!=null){
               System.out.println("Si se conectó mi bro");
           }
           
            objProductos = new Productos();
            objClientes = new Clientes();
            objPedidos = new Pedidos();

            Clientes cli = objClientes.InfoClientes("jessi","3318869601","cuauhtemoc 43 A","jessicaramos8354@gmail.com","2");

            System.out.println(cli.nombre + " " + cli.direccion + " " + cli.email + " " + cli.id + " " + cli.numTel);

            Pedidos ped = objPedidos.InfoPedidos("1223","2026-06-02","En camino","600","2");

            System.out.println(ped.id_pedido + " " + ped.fecha + " " + ped.estado + " " + ped.total + " " + ped.cantidad);

            Productos pro = objProductos.InfoProductos("adidas","5000","grande","negros","tenis");

            System.out.println(pro.marca + " " + pro.precio + " " + pro.tamaño + " " + pro.color + " " + pro.nombre);

            ejecutarFunciones(objConnection, cli, ped, pro);
       }catch(SQLException e){
           System.err.println("No se conectó wey");
           System.err.println(e.toString());
       }
   
       
        
    /*
     Clientes cli=objClientes.InfoClientes("jessi","3318869601","cuauhtemoc 43 A","jessicaramos8354@gmail.com","2");
      System.out.println(cli.nombre + " " + cli.direccion + " " + cli.email + " " + cli.id + " " + cli.numTel);
     objClientes.InfoClientes("Antoine","3329281630","camino viejo a santa cruz 7","antoinesester@gmail.com","2");
      System.out.println(cli.nombre + " " + cli.direccion + " " + cli.email + " " + cli.id+ " " + cli.numTel);
        
     Pedidos ped = objPedidos.InfoPedidos("01223","02/06/2026","En camino","600 pesos ","2 pares");
      System.out.println(ped.id_pedido + " " + ped.fecha + " " + ped.estado + " " + ped.total+ " " + ped.cantidad);
     
     Productos pro=objProductos.InfoProductos("adidas" , "5,000","grande","negros", "tenis");
      System.out.println(pro.marca + " " + pro.precio + " " + pro.tamaño + " " + pro.color + " " + pro.nombre);
     
      Pedidos pe=objPedidos.InfoPedidos("51" , "18/07/2026", "normal", "2,000", "5");
      System.out.println(pe.id_pedido + " " + pe.fecha + " " + pe.estado + " " + pe.total + " " + pe.cantidad);
     */
    }
}     
    
   


    
    
 
    
    

