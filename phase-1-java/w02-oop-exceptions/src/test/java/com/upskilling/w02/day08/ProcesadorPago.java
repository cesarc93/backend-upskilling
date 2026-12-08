package com.upskilling.w02.day08;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProcesadorPagoTest {

    @Test
    void deberiaCobrarConTarjetaYActualizarEstadoAPagado() {
        Dinero limite = Dinero.de(1000.00, "MXN");
        ProcesadorPago procesador = new ProcesadorPago(new PagoTarjeta("4242", limite));

        EstrategiaPago.ResultadoPago resultado = procesador.cobrarPedido(Dinero.de(450.00, "MXN"));

        assertTrue(resultado.exitoso());
        assertEquals(new BigDecimal("450.00"), resultado.montoCobrado().cantidad());
        assertEquals(EstadoPedido.PAGADO, procesador.obtenerEstadoPedido());
    }

    @Test
    void deberiaCambiarEstrategiaEnTiempoDeEjecucionAEfectivoYCalcularCambio() {
        //composición
        ProcesadorPago procesador = new ProcesadorPago(
                new PagoTarjeta("9999", Dinero.de(100.00, "MXN"))
        );

        // Primer intento con tarjeta supera el límite de 100 MXN
        EstrategiaPago.ResultadoPago falloTarjeta = procesador.cobrarPedido(Dinero.de(350.00, "MXN"));
        assertFalse(falloTarjeta.exitoso());
        assertEquals(EstadoPedido.PENDIENTE, procesador.obtenerEstadoPedido());

        // Se cambia dinámicamente la estrategia de pago por composición
        procesador.cambiarEstrategia(new PagoEfectivo(Dinero.de(500.00, "MXN")));
        EstrategiaPago.ResultadoPago exitoEfectivo = procesador.cobrarPedido(Dinero.de(350.00, "MXN"));

        assertTrue(exitoEfectivo.exitoso());
        assertTrue(exitoEfectivo.detalle().contains("Cambio: MXN 150.00"));
        assertEquals(EstadoPedido.PAGADO, procesador.obtenerEstadoPedido());
    }

    @Test
    void deberiaRechazarCobroSiPedidoYaEstaPagadoOMontoEsCero() {
        ProcesadorPago procesador = new ProcesadorPago(
                new PagoEfectivo(Dinero.de(200.00, "MXN"))
        );

        EstrategiaPago.ResultadoPago montoCero = procesador.cobrarPedido(Dinero.de(0.0, "MXN"));
        assertFalse(montoCero.exitoso());
        assertEquals(EstadoPedido.PENDIENTE, procesador.obtenerEstadoPedido());

        procesador.cobrarPedido(Dinero.de(100.00, "MXN"));
        assertEquals(EstadoPedido.PAGADO, procesador.obtenerEstadoPedido());

        EstrategiaPago.ResultadoPago segundoCobro = procesador.cobrarPedido(Dinero.de(100.00, "MXN"));
        assertFalse(segundoCobro.exitoso());
    }

    @Test
    void deberiaValidarTransicionesDeEstadoDespuesDelPago() {
        ProcesadorPago procesador = new ProcesadorPago(
                new PagoEfectivo(Dinero.de(300.00, "MXN"))
        );
        procesador.cobrarPedido(Dinero.de(250.00, "MXN"));
        procesador.marcarComoEnviado();

        assertEquals(EstadoPedido.ENVIADO, procesador.obtenerEstadoPedido());
        assertThrows(IllegalStateException.class, procesador::cancelarPedido);
    }
}