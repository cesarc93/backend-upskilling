package com.upskilling.w02.day08;

import java.util.Objects;

public class ProcesadorPago {

    private EstrategiaPago estrategia;
    private EstadoPedido estadoPedido;

    public ProcesadorPago(EstrategiaPago estrategiaInicial) {
        this.estrategia = Objects.requireNonNull(
                estrategiaInicial,
                "La estrategia inicial no puede ser nula"
        );
        this.estadoPedido = EstadoPedido.PENDIENTE;
    }
    public void cambiarEstrategia(EstrategiaPago nuevaEstrategia) {
        this.estrategia = Objects.requireNonNull(
                nuevaEstrategia,
                "La nueva estrategia no puede ser nula"
        );
    }

    public EstadoPedido obtenerEstadoPedido() {
        return estadoPedido;
    }

    public EstrategiaPago.ResultadoPago cobrarPedido(Dinero totalPedido) {
        if (estadoPedido != EstadoPedido.PENDIENTE) {
            return EstrategiaPago.ResultadoPago.fallido(
                    estrategia.nombreMetodo(),
                    "Solo se pueden cobrar pedidos en estado PENDIENTE (actual: " + estadoPedido + ")"
            );
        }

        EstrategiaPago.ResultadoPago resultado = estrategia.procesarConValidacion(totalPedido);
        if (resultado.exitoso()) {
            this.estadoPedido = this.estadoPedido.cambiarA(EstadoPedido.PAGADO);
        }
        return resultado;
    }

    public void marcarComoEnviado() {
        this.estadoPedido = this.estadoPedido.cambiarA(EstadoPedido.ENVIADO);
    }

    public void cancelarPedido() {
        this.estadoPedido = this.estadoPedido.cambiarA(EstadoPedido.CANCELADO);
    }

}
