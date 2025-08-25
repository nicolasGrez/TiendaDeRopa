/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiendaderopa;

/**
 *
 * @author admin
 */
public class DescuentoGeneralCommand implements Command {
    private final Component producto;

    public DescuentoGeneralCommand(Component producto) {
        this.producto = producto;
    }

    @Override
    public void ejecutar() {
        Component conDescuento = new TenPercentDiscount(producto);
        System.out.println("Producto con descuento general:");
        System.out.println(conDescuento.getDescripcion() + " - Precio: $" + conDescuento.getPrecio());
    }
}