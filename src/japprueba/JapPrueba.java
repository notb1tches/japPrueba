/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package japprueba;

/**
 *
 * @author pablo
 */
public class JapPrueba {

   
    public static Productos objProductos;
    public static Clientes objClientes;
    public static Pedidos objPedidos;
    
   
    
    public static void main(String[] args) {
    objProductos = new Productos();
    objClientes = new Clientes();  
    objPedidos = new Pedidos();   
     
    Clientes cli = objClientes.InfoClientes("Antoine","3329281630","camino viejo a santa cruz 7","antoinesester@gmail.com","2");

        System.out.println(cli.nombre + " " + cli.direccion + " " + cli.email + " " + cli.id+ " " + cli.numTel);
        
         Pedidos ped = objPedidos.InfoPedidos("01223","02/06/2026","En camino","600 pesos ","2 pares");
          System.out.println(ped.id_pedido + " " + ped.fecha + " " + ped.estado + " " + ped.total+ " " + ped.cantidad);
    }
   

        
    

}
    
    
 
    
    

