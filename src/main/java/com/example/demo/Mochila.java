package com.example.demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mochila implements AccionesMochila {

    public static final double PESO_MAXIMO = 3.0;

    private final List<Objeto> objetos = new ArrayList<>();
    private double pesoAcumulado = 0.0;

    @Override
    public void agregar(List<Objeto> nuevos) {
        if (superaPeso(nuevos)) {
            throw new PesoExcedidoException(pesoAcumulado + sumar(nuevos), PESO_MAXIMO);
        }
        objetos.addAll(nuevos);
        pesoAcumulado += sumar(nuevos);
    }

    @Override
    public boolean quitar(Objeto objeto) {
        boolean quitado = objetos.remove(objeto);
        if (quitado) {
            pesoAcumulado -= objeto.getPeso();
        }
        return quitado;
    }

    @Override
    public List<Objeto> listar() {
        return Collections.unmodifiableList(objetos);
    }

    @Override
    public boolean superaPeso(List<Objeto> nuevos) {
        return pesoAcumulado + sumar(nuevos) > PESO_MAXIMO;
    }

    private static double sumar(List<Objeto> lista) {
        return lista.stream().mapToDouble(Objeto::getPeso).sum();
    }

    // Getters para que Jackson serialice la respuesta
    public List<Objeto> getObjetos() { return listar(); }
    public double getPesoAcumulado() { return pesoAcumulado; }
    public double getPesoMaximo() { return PESO_MAXIMO; }
}
