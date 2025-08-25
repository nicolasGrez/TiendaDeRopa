/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiendaderopa;

/**
 *
 * @author admin
 */
public class TenPercentDiscount extends Decorator {
    public TenPercentDiscount(Component producto) {
        super(producto);
    }

    @Override
    public double getPrecio() {
        return producto.getPrecio() * 0.9; // 10% de descuento
    }

    @Override
    public String getDescripcion() {
        return producto.getDescripcion() + " + 10% Descuento";
    }
}