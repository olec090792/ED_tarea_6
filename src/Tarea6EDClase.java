/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class Tarea6EDClase {
    public void aplicarDescuento(double precioProducto, int numeroProductos){
        double total;
    if(numeroProductos>3)
        precioProducto-=5;
            if (numeroProductos!=0){
            total = precioProducto*DESCUENTO_20_POR_CIENTO;
            imprimirTotal(total);
        }else {
            total = precioProducto*DESCUENTO_5_POR_CIENTO;
            imprimirTotal(total);
        }   

    }

    private void imprimirTotal(double total) {
        System.out.println("El total a pagar es:"+total);
        System.out.println("Enviado");
    }
    private static final double DESCUENTO_20_POR_CIENTO = 0.8;
    private static final double DESCUENTO_5_POR_CIENTO = 0.95;
}
