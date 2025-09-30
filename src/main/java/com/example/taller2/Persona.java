package com.example.taller2;

public class Persona {
    private String nombre;
    private String edad;
    private String genero;
    private String ciudad;

    public Persona(String nombre, String edad, String genero, String ciudad) {
        this.nombre = nombre;
        this.edad = edad;
        this.genero = genero;
        this.ciudad = ciudad;
    }


    public String nombre() {
        return nombre;
    }

    public String edad() {
        return edad;
    }

    public String genero() {
        return genero;
    }

    public String ciudad() {
        return ciudad;
    }


    public String getNombre() {
        return nombre;
    }

    public String getEdad() {
        return edad;
    }

    public String getGenero() {
        return genero;
    }

    public String getCiudad() {
        return ciudad;
    }

    @Override
    public String toString() {
        return "nombre='" + nombre + '\'' +
                ", edad='" + edad + '\'' +
                ", genero='" + genero + '\'' +
                ", ciudad='" + ciudad + '\'' +
                '}';
    }
}
