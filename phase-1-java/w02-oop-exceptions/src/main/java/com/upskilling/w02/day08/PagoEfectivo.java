package com.upskilling.w02.day08;

import java.util.Objects;

public class PagoEfectivo implements EstrategiaPago {

    private final Dinero efectivoRecibido;

    public PagoEfectivo(Dinero efectivoRecibido) {
        this.efectivoRecibido = Objects.requireNonNull(
                efectivoRecibido,
                "El efectivo recibido no puede ser nulo"
        );
    }

    @Override
    public ResultadoPago pagar(Dinero monto) {
        Objects.requireNonNull(monto, "El monto a pagar no puede ser nulo");
        if (!efectivoRecibido.moneda().equals(monto.moneda())) {
            return ResultadoPago.fallido(nombreMetodo(), "La moneda del efectivo no coincide con el pedido");
        }
        if (!efectivoRecibido.esMayorOIgualQue(monto)) {
            return ResultadoPago.fallido(nombreMetodo(), "Efectivo insuficiente para cubrir el total");
        }
        Dinero cambio = efectivoRecibido.restar(monto);
        return ResultadoPago.exitoso(
                nombreMetodo(),
                monto,
                "Cambio: " + cambio.formatear()
        );
    }

    @Override
    public String nombreMetodo() {
        return "Efectivo";
    }
}