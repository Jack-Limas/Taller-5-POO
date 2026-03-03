package com.taller.pagos.controller;

import com.taller.pagos.model.Pago;
import com.taller.pagos.model.Pedido;
import com.taller.pagos.service.PagoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @PostMapping
    public ResponseEntity<?> crearPago(
            @RequestParam Long idPago,
            @RequestParam double monto,
            @RequestParam Long idPedido,
            @RequestParam String descripcionPedido) {

        try {
            Pedido pedido = new Pedido(idPedido, descripcionPedido);
            Pago pago = new Pago(idPago, monto, pedido);
            Pago pagoGuardado = pagoService.registrarPago(pago);
            return ResponseEntity.ok(pagoGuardado);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Pago>> obtenerPagos() {
        return ResponseEntity.ok(pagoService.listarPagos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPagoPorId(@PathVariable Long id) {

        Pago pago = pagoService.buscarPorId(id);

        if (pago == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pago);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarPago(@PathVariable Long id) {

        boolean eliminado = pagoService.eliminarPago(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Pago eliminado correctamente");
    }
}