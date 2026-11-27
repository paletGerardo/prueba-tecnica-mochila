package com.example.demo;

public class Objeto implements AccionesObjetos {

    private final String tipo;
    private final String tamanio;
    private final double peso;

    public Objeto(String tipo, String tamanio, double peso) {
        this.tipo = tipo;
        this.tamanio = tamanio;
        this.peso = peso;
    }

    public String getTipo() { return tipo; }
    public String getTamanio() { return tamanio; }
    public double getPeso() { return peso; }

    @Override public void abrir() { }
    @Override public void cerrar() { }
    @Override public void prender() { }
    @Override public void apagar() { }
}
