package com.taller.pagos.service;

import com.taller.pagos.model.Pago;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class PagoService {

    private final List<Pago> pagos;

    public PagoService() {
        this.pagos = new ArrayList<>();
    }

    public Pago registrarPago(Pago pago) {
        pago.procesarPago();
        pagos.add(pago);
        return pago;
    }

    public List<Pago> listarPagos() {
        return Collections.unmodifiableList(pagos);
    }

    public Pago buscarPorId(Long id) {
        return pagos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public boolean eliminarPago(Long id) {
        return pagos.removeIf(p -> p.getId().equals(id));
    }
}