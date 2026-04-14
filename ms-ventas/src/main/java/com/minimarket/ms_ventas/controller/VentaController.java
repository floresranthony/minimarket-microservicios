package com.minimarket.ms_ventas.controller;

import com.minimarket.ms_ventas.entity.Venta;
import com.minimarket.ms_ventas.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
@RequiredArgsConstructor
public class VentaController {

    private final VentaService ventaService;

    @GetMapping
    public ResponseEntity<List<Venta>> listarTodas() {
        return ResponseEntity.ok(ventaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venta> buscarPorId(@PathVariable Long id) {
        return ventaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Venta>> buscarPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(ventaService.buscarPorCliente(clienteId));
    }

    @GetMapping("/producto/{productoId}")
    public ResponseEntity<List<Venta>> buscarPorProducto(@PathVariable Long productoId) {
        return ResponseEntity.ok(ventaService.buscarPorProducto(productoId));
    }

    @PostMapping
    public ResponseEntity<?> registrarVenta(
            @RequestParam Long clienteId,
            @RequestParam Long productoId,
            @RequestParam Integer cantidad) {
        try {
            Venta venta = ventaService.registrarVenta(clienteId, productoId, cantidad);
            return ResponseEntity.status(HttpStatus.CREATED).body(venta);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (ventaService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
