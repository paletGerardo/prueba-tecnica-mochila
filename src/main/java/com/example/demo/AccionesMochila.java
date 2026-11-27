package com.example.demo;

import java.util.List;

public interface AccionesMochila {
    void agregar(List<Objeto> objetos);
    boolean quitar(Objeto objeto);
    List<Objeto> listar();
    boolean superaPeso(List<Objeto> objetos);
}
