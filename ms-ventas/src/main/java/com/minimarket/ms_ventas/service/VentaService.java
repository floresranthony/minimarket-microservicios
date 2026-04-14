package com.minimarket.ms_ventas.service;

import com.minimarket.ms_ventas.client.ClienteClient;
import com.minimarket.ms_ventas.client.ProductoClient;
import com.minimarket.ms_ventas.dto.ClienteDTO;
import com.minimarket.ms_ventas.dto.ProductoDTO;
import com.minimarket.ms_ventas.entity.Venta;
import com.minimarket.ms_ventas.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VentaService {

    private final VentaRepository ventaRepository;
    private final ClienteClient clienteClient;
    private final ProductoClient productoClient;

    public List<Venta> listarTodas() {
        return ventaRepository.findAll();
    }

    public Optional<Venta> buscarPorId(Long id) {
        return ventaRepository.findById(id);
    }

    public List<Venta> buscarPorCliente(Long clienteId) {
        return ventaRepository.findByClienteId(clienteId);
    }

    public List<Venta> buscarPorProducto(Long productoId) {
        return ventaRepository.findByProductoId(productoId);
    }

    public Venta registrarVenta(Long clienteId, Long productoId, Integer cantidad) {
        // Validar que el cliente existe
        ClienteDTO cliente = clienteClient.buscarPorId(clienteId);
        if (cliente == null) {
            throw new RuntimeException("Cliente no encontrado con ID: " + clienteId);
        }

        // Validar que el producto existe y tiene stock suficiente
        ProductoDTO producto = productoClient.buscarPorId(productoId);
        if (producto == null) {
            throw new RuntimeException("Producto no encontrado con ID: " + productoId);
        }
        if (producto.getStock() < cantidad) {
            throw new RuntimeException("Stock insuficiente. Disponible: " + producto.getStock());
        }

        // Calcular total
        BigDecimal total = producto.getPrecio().multiply(BigDecimal.valueOf(cantidad));

        // Descontar stock en ms-productos
        productoClient.descontarStock(productoId, cantidad);

        // Crear y guardar la venta
        Venta venta = Venta.builder()
                .clienteId(clienteId)
                .productoId(productoId)
                .cantidad(cantidad)
                .total(total)
                .fecha(LocalDateTime.now())
                .build();

        return ventaRepository.save(venta);
    }

    public boolean eliminar(Long id) {
        if (ventaRepository.existsById(id)) {
            ventaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
