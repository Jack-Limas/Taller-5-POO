package com.taller.pagos.model;

import java.time.LocalDateTime;

public class Pago {

    private Long id;
    private double monto;
    private LocalDateTime fecha;
    private String estado;
    private Pedido pedido;

    public Pago(Long id, double monto, Pedido pedido) {
        this.id = id;
        this.monto = monto;
        this.pedido = pedido;
        this.fecha = LocalDateTime.now();
        this.estado = "PENDIENTE";
        validarMonto();
    }

    private void validarMonto() {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }
    }

    public void procesarPago() {
        this.estado = "PROCESADO";
    }

    public Long getId() {
        return id;
    }

    public double getMonto() {
        return monto;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public Pedido getPedido() {
        return pedido;
    }
}