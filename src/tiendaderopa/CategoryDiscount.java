/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiendaderopa;

/**
 *
 * @author admin
 */
public class CategoryDiscount extends Decorator {
    private final String categoria;

    public CategoryDiscount(Component producto, String categoria) {
        super(producto);
        this.categoria = categoria;
    }

    @Override
    public double getPrecio() {
        if (producto.getDescripcion().toLowerCase().contains(categoria.toLowerCase())) {
            return producto.getPrecio() * 0.8; // 20% de descuento
        }
        return producto.getPrecio();
    }

    @Override
    public String getDescripcion() {
        return producto.getDescripcion() + " + 20% Descuento en categoria: " + categoria;
    }
}