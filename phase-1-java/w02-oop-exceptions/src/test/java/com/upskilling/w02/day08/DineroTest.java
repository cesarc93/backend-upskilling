package com.upskilling.w02.day08;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DineroTest {

    private static final Currency MXN = Currency.getInstance("MXN");
    private static final Currency USD = Currency.getInstance("USD");

    @Test
    void deberiaCrearDineroYRedondearADosDecimales() {
        Dinero monto = Dinero.de(125.456, "mxn");

        assertEquals(new BigDecimal("125.46"), monto.cantidad());
        assertEquals(MXN, monto.moneda());
        assertEquals("MXN 125.46", monto.formatear());
    }

    @Test
    void deberiaSumarRestarYMultiplicarMontosDeLaMismaMoneda() {
        Dinero inicial = Dinero.de(200.00, "MXN");
        Dinero extra = Dinero.de(50.50, "MXN");

        Dinero total = inicial.sumar(extra);
        Dinero restante = total.restar(Dinero.de(75.25, "MXN"));
        Dinero conDescuento = restante.multiplicar(0.5);

        assertEquals(new BigDecimal("250.50"), total.cantidad());
        assertEquals(new BigDecimal("175.25"), restante.cantidad());
        assertEquals(new BigDecimal("87.63"), conDescuento.cantidad());
        assertTrue(total.esMayorOIgualQue(inicial));
        assertFalse(extra.esMayorOIgualQue(inicial));
    }

    @Test
    void deberiaRechazarCantidadNegativaORestaQueResulteNegativa() {
        assertThrows(IllegalArgumentException.class, () -> Dinero.de(-10.0, "MXN"));

        Dinero saldo = Dinero.de(50.0, "MXN");
        Dinero retiroExcesivo = Dinero.de(80.0, "MXN");
        assertThrows(IllegalArgumentException.class, () -> saldo.restar(retiroExcesivo));
    }

    @Test
    void deberiaRechazarOperacionesConMonedasDiferentes() {
        Dinero pesos = Dinero.de(100.0, "MXN");
        Dinero dolares = Dinero.de(10.0, "USD");

        assertThrows(IllegalArgumentException.class, () -> pesos.sumar(dolares));
        assertThrows(IllegalArgumentException.class, () -> pesos.restar(dolares));
        assertThrows(IllegalArgumentException.class, () -> pesos.esMayorOIgualQue(dolares));
        assertEquals(USD, dolares.moneda());
    }
}