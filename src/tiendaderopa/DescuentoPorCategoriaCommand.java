/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiendaderopa;

/**
 *
 * @author admin
 */
public class DescuentoPorCategoriaCommand implements Command {
    private final Component producto;
    private final String categoria;

    public DescuentoPorCategoriaCommand(Component producto, String categoria) {
        this.producto = producto;
        this.categoria = categoria;
    }

    @Override
    public void ejecutar() {
        Component conDescuento = new CategoryDiscount(producto, categoria);
        System.out.println("Producto con descuento por categoria:");
        System.out.println(conDescuento.getDescripcion() + " - Precio: $" + conDescuento.getPrecio());
    }
}