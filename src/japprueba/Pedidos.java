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
}

