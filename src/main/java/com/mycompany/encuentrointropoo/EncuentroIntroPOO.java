package com.mycompany.encuentrointropoo;

public class EncuentroIntroPOO {

    public static void main(String[] args) {
        // PRODUCTO
        Producto producto = new Producto("Televisor", 5, 500000.0);

        System.out.println("");
        System.out.println("Mostramos info inicial");
        producto.mostrarInfo();

        System.out.println("");
        System.out.println("Vendemos 4 productos");
        producto.vender(4);

        System.out.println("");
        System.out.println("Mostramos info con la venta realizada");
        producto.mostrarInfo();

        System.out.println("");
        System.out.println("Intentamos vender una cantidad que supere el stock");
        producto.vender(4);

        System.out.println("");
        System.out.println("Verificamos que no hubo modificaciones en nuestro producto");
        producto.mostrarInfo();

        // Seteamos una nueva cantidad
        producto.setStock(producto.getStock() + 10);

        System.out.println("");
        System.out.println("Mostramos el producto con su nuevo stock");
        producto.mostrarInfo();
        
        // PERRO
        // Instanciamos un perro
        Perro perro1 = new Perro(); // Con constructor sin parametros
        Perro perro2 = new Perro("Luna", "Labrador", 14); // Con constructor con todos los parametros

        // Le damos valores a los atributos a traves de setter
        perro1.setNombre("Ipa");
        perro1.setRaza("Bulldog");
        perro1.setEdad(5);

        // Mostramos datos a traves del metodo toString
        System.out.println(perro1.toString());

        // Mostramos los datos a traves del metodo mostrarInfo
        perro2.mostrarInfo();
    }
}
