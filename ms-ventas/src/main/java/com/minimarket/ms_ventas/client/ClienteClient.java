package com.minimarket.ms_ventas.client;

import com.minimarket.ms_ventas.dto.ClienteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-clientes", url = "${clientes.service.url:http://localhost:8081}")
public interface ClienteClient {

    @GetMapping("/api/clientes/{id}")
    ClienteDTO buscarPorId(@PathVariable("id") Long id);
}
