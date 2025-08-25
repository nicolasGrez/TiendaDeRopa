/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiendaderopa;

/**
 *
 * @author admin
 */
public class TiendaDeRopa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Component producto1 = new Product("Camisa deportiva", 10000);

        // Aplicar descuentos usando comandos
        Command comando1 = new DescuentoGeneralCommand(producto1);
        Command comando2 = new DescuentoPorCategoriaCommand(producto1, "camisa");

        comando1.ejecutar();
        comando2.ejecutar();
    }
}