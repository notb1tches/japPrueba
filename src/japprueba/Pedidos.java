/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package japprueba;

/**
 *
 * @author franc
 */
public class Pedidos {
public String id_pedido;
public String fecha;
public String estado;
public String total;
public String cantidad;

public Pedidos InfoPedidos(String id_pedido,String fecha,String estado,String total,String cantidad){
       Pedidos pe= new Pedidos();
       pe.id_pedido=id_pedido;
       pe.fecha=fecha;
       pe.estado=estado;
       pe.total= total;
       pe.cantidad=cantidad;
       
       
       
       return pe;
    
    
}
}