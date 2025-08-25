package com.mycompany.encuentrointropoo;

public class Producto {

    private String nombre;
    private int stock;
    private double precio;

    // Constructor con atributos
    public Producto(String nombre, int stock, double precio) {
        this.nombre = nombre;
        this.stock = stock;
        this.precio = precio;
    }
    
    // Metodos getter y setter
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock > 0) {
            this.stock = stock;
        }
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (stock > 0) {
            this.precio = precio;
        }
    }
    
    public void mostrarInfo(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Stock: " + stock);
        System.out.println("Precio: " + precio);
    }

    @Override
    public String toString() {
        return "Producto{" + "nombre=" + nombre + ", stock=" + stock + ", precio=" + precio + '}';
    }
    
    public void vender(int cantidad){
        if(cantidad <= stock){
            stock -= cantidad;
            System.out.println("Se vendieron " + cantidad + " unidades");
        } else {
            System.out.println("Stock insuficiente, solo quedan " + stock + " unidades");
        }
    }

}
