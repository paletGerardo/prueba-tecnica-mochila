package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class MochilaController {

    @PostMapping("/mochila")
    public ResponseEntity<?> crearMochila(@RequestBody List<ObjetoRequest> objetosReq) {
        if (objetosReq == null || objetosReq.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Debe enviar al menos un objeto"));
        }
        for (ObjetoRequest req : objetosReq) {
            if (req == null || req.peso == null || req.peso <= 0) {
                return ResponseEntity.badRequest().body(Map.of("error", "Cada objeto debe tener un peso mayor a 0"));
            }
        }

        List<Objeto> objetos = objetosReq.stream()
                .map(r -> new Objeto(r.tipo, r.tamanio, r.peso))
                .toList();

        Mochila mochila = new Mochila();
        mochila.agregar(objetos);
        return ResponseEntity.ok(mochila);
    }

    @ExceptionHandler(PesoExcedidoException.class)
    public ResponseEntity<Map<String, String>> pesoExcedido(PesoExcedidoException e) {
        return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
    }
}
