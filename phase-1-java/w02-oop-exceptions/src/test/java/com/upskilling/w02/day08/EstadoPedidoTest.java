package com.upskilling.w02.day08;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EstadoPedidoTest {

    @Test
    void deberiaPermitirFlujoCompletoDePedidoExitoso() {
        EstadoPedido estado = EstadoPedido.PENDIENTE;
        assertEquals("El pedido ha sido creado y espera pago", estado.obtenerDescripcion());

        estado = estado.cambiarA(EstadoPedido.PAGADO);
        assertEquals(EstadoPedido.PAGADO, estado);

        estado = estado.cambiarA(EstadoPedido.ENVIADO);
        assertEquals(EstadoPedido.ENVIADO, estado);

        estado = estado.cambiarA(EstadoPedido.ENTREGADO);
        assertEquals(EstadoPedido.ENTREGADO, estado);
        assertTrue(estado.esEstadoFinal());
    }

    @Test
    void deberiaPermitirCancelarSoloCuandoElEstadoLoPermite() {
        assertTrue(EstadoPedido.PENDIENTE.sePuedeCancelar());
        assertTrue(EstadoPedido.PAGADO.sePuedeCancelar());
        assertFalse(EstadoPedido.ENVIADO.sePuedeCancelar());
        assertFalse(EstadoPedido.ENTREGADO.sePuedeCancelar());
        assertFalse(EstadoPedido.CANCELADO.sePuedeCancelar());

        EstadoPedido cancelado = EstadoPedido.PENDIENTE.cambiarA(EstadoPedido.CANCELADO);
        assertEquals(EstadoPedido.CANCELADO, cancelado);
        assertTrue(cancelado.esEstadoFinal());
    }

    @Test
    void deberiaRechazarTransicionesInvalidasOEstadoNulo() {
        assertFalse(EstadoPedido.PENDIENTE.puedeCambiarA(null));
        assertFalse(EstadoPedido.PENDIENTE.puedeCambiarA(EstadoPedido.ENVIADO));
        assertFalse(EstadoPedido.ENVIADO.puedeCambiarA(EstadoPedido.CANCELADO));

        assertThrows(IllegalStateException.class,
                () -> EstadoPedido.PENDIENTE.cambiarA(EstadoPedido.ENTREGADO)
        );
        assertThrows(
                IllegalStateException.class,
                () -> EstadoPedido.ENTREGADO.cambiarA(EstadoPedido.PAGADO)
        );
        assertThrows(
                IllegalStateException.class,
                () -> EstadoPedido.CANCELADO.cambiarA(EstadoPedido.PENDIENTE)
        );
    }
}