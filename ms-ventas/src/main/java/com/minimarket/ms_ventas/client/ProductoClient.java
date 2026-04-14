package com.minimarket.ms_ventas.client;

import com.minimarket.ms_ventas.dto.ProductoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ms-productos", url = "${productos.service.url:http://localhost:8082}")
public interface ProductoClient {

    @GetMapping("/api/productos/{id}")
    ProductoDTO buscarPorId(@PathVariable("id") Long id);

    @PutMapping("/api/productos/{id}/descontar-stock")
    String descontarStock(@PathVariable("id") Long id, @RequestParam("cantidad") Integer cantidad);
}
