package com.upskilling.w02.day09;

import org.junit.jupiter.api.Test;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Comprueba que una cuenta se cree con un saldo válido.
    @Test
    void crearCuentaSaldoValido() {

        CuentaBancaria cuenta = new CuentaBancaria(1000);

        assertEquals(1000, cuenta.consultarSaldo());
    }


    // Comprueba que se lance una unchecked exception cuando el saldo inicial es negativo.
    @Test
    void crearCuentaSaldoNegativo() {
        assertThrows(
                IllegalArgumentException.class, () -> new CuentaBancaria(-100)
        );
    }


    // Comprueba que se consulte correctamente el saldo.
    @Test
    void consultarSaldo() {

        CuentaBancaria cuenta = new CuentaBancaria(500);

        assertEquals(500, cuenta.consultarSaldo());
    }


    // Comprueba que un retiro válido actualice el saldo.
    @Test
    void retirarCantidadValida() throws SaldoInsuficienteException {

        CuentaBancaria cuenta = new CuentaBancaria(1000);

        cuenta.retirar(300);

        assertEquals(700, cuenta.consultarSaldo());
    }


    // Comprueba que una cantidad negativa genere una unchecked exception.
    @Test
    void retirarCantidadNegativa() {

        CuentaBancaria cuenta = new CuentaBancaria(1000);

        assertThrows(
                IllegalArgumentException.class,
                () -> cuenta.retirar(-100)
        );
    }


    // Comprueba que retirar más dinero del disponible genere una checked exception.
    @Test
    void retirarSaldoInsuficiente() {

        CuentaBancaria cuenta = new CuentaBancaria(500);

        assertThrows(
                SaldoInsuficienteException.class,
                () -> cuenta.retirar(1000)
        );
    }


    // Comprueba que un depósito válido actualice el saldo.
    @Test
    void depositarCantidadValida() {

        CuentaBancaria cuenta = new CuentaBancaria(500);

        cuenta.depositar(200);

        assertEquals(700, cuenta.consultarSaldo());
    }

    // Comprueba que una transferencia válida actualice los saldos de ambas cuentas.
    @Test
    void transferenciaValida() {

        CuentaBancaria origen = new CuentaBancaria(1000);
        CuentaBancaria destino = new CuentaBancaria(500);

        TransferenciaService servicio = new TransferenciaService();

        servicio.transferir(origen, destino, 300);

        assertEquals(700, origen.consultarSaldo());
        assertEquals(800, destino.consultarSaldo());
    }


    // Comprueba que una transferencia sin saldo suficiente genere una excepción personalizada unchecked.
    @Test
    void transferenciaSaldoInsuficiente() {

        CuentaBancaria origen = new CuentaBancaria(500);
        CuentaBancaria destino = new CuentaBancaria(300);

        TransferenciaService servicio = new TransferenciaService();

        assertThrows(
                TransferenciaException.class,
                () -> servicio.transferir(origen, destino, 1000)
        );

        // Comprueba que los saldos originales se conserven.
        assertEquals(500, origen.consultarSaldo());
        assertEquals(300, destino.consultarSaldo());
    }


    // Comprueba el encadenamiento de excepciones: la causa original debe ser SaldoInsuficienteException.
    @Test
    void transferenciaConservaCausaOriginal() {

        CuentaBancaria origen = new CuentaBancaria(500);
        CuentaBancaria destino = new CuentaBancaria(300);

        TransferenciaService servicio = new TransferenciaService();

        TransferenciaException excepcion = assertThrows(
                TransferenciaException.class,
                () -> servicio.transferir(origen, destino, 1000)
        );

        assertNotNull(excepcion.getCause());

        assertInstanceOf(
                SaldoInsuficienteException.class,
                excepcion.getCause()
        );
    }


    // Comprueba que no se permitan cantidades negativas en una transferencia.
    @Test
    void transferenciaCantidadNegativa() {

        CuentaBancaria origen = new CuentaBancaria(1000);
        CuentaBancaria destino = new CuentaBancaria(500);

        TransferenciaService servicio = new TransferenciaService();

        assertThrows(
                IllegalArgumentException.class,
                () -> servicio.transferir(origen, destino, -100)
        );
    }

    // Comprueba que no se pueda transferir a la misma cuenta.
    @Test
    void transferenciaMismaCuenta() {

        CuentaBancaria cuenta = new CuentaBancaria(1000);

        TransferenciaService servicio = new TransferenciaService();

        assertThrows(
                IllegalArgumentException.class,
                () -> servicio.transferir(cuenta, cuenta, 100)
        );
    }

    // Comprueba que AutoCloseable cierre el recurso automáticamente mediante try-with-resources.
    @Test
    void cerrarRegistroOperacion() {

        RegistroOperacion registro;

        try (RegistroOperacion recurso = new RegistroOperacion()) {

            registro = recurso;

            assertFalse(recurso.estaCerrado());
        }

        assertTrue(registro.estaCerrado());
    }

    // Comprueba que el recurso también se cierre cuando ocurre una excepción dentro del try.
    @Test
    void cerrarRecursoAunqueOcurraUnaExcepcion() {

        RegistroOperacion[] referencia = new RegistroOperacion[1];

        assertThrows(
                IllegalArgumentException.class,
                () -> {
                    try (RegistroOperacion recurso = new RegistroOperacion()) {

                        referencia[0] = recurso;

                        throw new IllegalArgumentException("Error de prueba");
                    }
                }
        );

        assertTrue(referencia[0].estaCerrado());
    }

    // Comprueba el funcionamiento del multi-catch implementado en la clase Main.
    @Test
    void procesarRetiroConMultiCatch() {

        CuentaBancaria cuenta = new CuentaBancaria(500);

        boolean resultado = Main.procesarRetiro(cuenta, 100);

        assertTrue(resultado);
        assertEquals(400, cuenta.consultarSaldo());
    }


    // Comprueba que multi-catch maneje un retiro fallido.
    @Test
    void procesarRetiroFallido() {

        CuentaBancaria cuenta = new CuentaBancaria(500);

        boolean resultado = Main.procesarRetiro(cuenta, 1000);

        assertFalse(resultado);
        assertEquals(500, cuenta.consultarSaldo());
    }
}
