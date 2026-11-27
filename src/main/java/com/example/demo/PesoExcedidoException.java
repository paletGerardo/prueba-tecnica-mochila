package com.example.demo;

public class PesoExcedidoException extends RuntimeException {
    public PesoExcedidoException(double pesoTotal, double pesoMaximo) {
        super("El peso total (" + pesoTotal + " kg) supera el maximo permitido de " + pesoMaximo + " kg");
    }
}
