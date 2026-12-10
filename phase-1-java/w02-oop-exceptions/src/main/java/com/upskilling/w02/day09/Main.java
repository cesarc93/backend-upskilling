package com.upskilling.w02.day09;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {

    private static final Logger logger =
            LoggerFactory.getLogger(Main.class);

    public static boolean procesarRetiro(
            CuentaBancaria cuenta,
            double cantidad) {

        try {

            cuenta.retirar(cantidad);

            logger.info("Retiro realizado correctamente");

            return true;

        } catch (
                SaldoInsuficienteException |
                IllegalArgumentException e
        ) {

            // Multi-catch: ambas excepciones reciben el mismo tratamiento.
            logger.error("No fue posible realizar el retiro", e);

            return false;
        }
    }

    public static void main(String[] args) {

        CuentaBancaria cuenta1 = new CuentaBancaria(1000);
        CuentaBancaria cuenta2 = new CuentaBancaria(500);

        TransferenciaService servicio = new TransferenciaService();

        servicio.transferir(cuenta1, cuenta2, 200);
    }
}
