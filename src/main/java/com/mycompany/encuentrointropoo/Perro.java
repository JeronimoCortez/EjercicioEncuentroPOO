package com.mycompany.encuentrointropoo;

public class Perro {
    private String nombre;
    private String raza;
    private int edad;
    
    public Perro(){
   
    }
    
    public Perro(String nombre, String raza, int edad){
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
    }
    
    // Getter
    public String getNombre(){
        return nombre;
    }
    
    public String getRaza(){
        return raza;
    }
    
    public int getEdad(){
        return edad;
    }
    
    // Setter
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setRaza(String raza){
        this.raza = raza;
    }
    
    public void setEdad(int edad){
        if(edad >= 0){
            this.edad = edad;
        } else {
            System.out.println("Edad invalida. No seteamos el dato");
        }  
    }
    
    public void mostrarInfo(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Raza: " + raza);
        System.out.println("Edad: " + edad);
    }

    @Override
    public String toString() {
        return "Perro{" + "nombre=" + nombre + ", raza=" + raza + ", edad=" + edad + '}';
    }

    public void hacerRuido(){
        System.out.println("El perro esta ladrando...");
    }
}
