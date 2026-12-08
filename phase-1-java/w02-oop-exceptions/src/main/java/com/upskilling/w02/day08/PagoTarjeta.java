package com.upskilling.w02.day08;

import java.util.Objects;

public class PagoTarjeta implements EstrategiaPago {

    private final String terminacionTarjeta;
    private final Dinero limitePorTransaccion;

    public PagoTarjeta(String terminacionTarjeta, Dinero limitePorTransaccion) {
        Objects.requireNonNull(terminacionTarjeta, "La terminación de tarjeta no puede ser nula");
        Objects.requireNonNull(limitePorTransaccion, "El límite por transacción no puede ser nulo");
        if (terminacionTarjeta.isBlank()) {
            throw new IllegalArgumentException("La terminación de tarjeta no puede estar vacía");
        }
        this.terminacionTarjeta = terminacionTarjeta.trim();
        this.limitePorTransaccion = limitePorTransaccion;
    }

    @Override
    public boolean soportaMonto(Dinero monto) {
        if (monto == null || monto.cantidad().signum() <= 0) {
            return false;
        }
        if (!monto.moneda().equals(limitePorTransaccion.moneda())) {
            return false;
        }
        return limitePorTransaccion.esMayorOIgualQue(monto);
    }

    @Override
    public ResultadoPago pagar(Dinero monto) {
        if (!soportaMonto(monto)) {
            return ResultadoPago.fallido(
                    nombreMetodo(),
                    "Monto no soportado o supera el límite de " + limitePorTransaccion.formatear()
            );
        }
        return ResultadoPago.exitoso(
                nombreMetodo(),
                monto,
                "TARJ-" + terminacionTarjeta
        );
    }

    @Override
    public String nombreMetodo() {
        return "Tarjeta (*" + terminacionTarjeta + ")";
    }
}