package com.minimarket.ms_ventas.repository;

import com.minimarket.ms_ventas.entity.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {

    List<Venta> findByClienteId(Long clienteId);

    List<Venta> findByProductoId(Long productoId);

    List<Venta> findByFechaBetween(LocalDateTime inicio, LocalDateTime fin);
}
