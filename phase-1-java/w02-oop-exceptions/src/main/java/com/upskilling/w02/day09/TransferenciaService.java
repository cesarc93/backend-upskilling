package com.upskilling.w02.day09;

//Esta clase contiene la lógica para realizar transferencias entre cuentas con SLF4J

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TransferenciaService {

    private static final Logger logger =
            LoggerFactory.getLogger(TransferenciaService.class);

    public void transferir(
            CuentaBancaria origen,
            CuentaBancaria destino,
            double cantidad) {

        // Se valida que las cuentas sean diferentes.
        if (origen == destino) {
            throw new IllegalArgumentException(
                    "No se puede transferir a la misma cuenta"
            );
        }

        // Se valida que la cantidad sea positiva.
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor que cero"
            );
        }

        logger.info("Iniciando transferencia");

        // try-with-resources cierra automáticamente el recurso.
        try (RegistroOperacion registro = new RegistroOperacion()) {

            // Se retira el dinero de la cuenta de origen.
            origen.retirar(cantidad);

            // Se deposita el dinero en la cuenta de destino.
            destino.depositar(cantidad);

            logger.info("Transferencia realizada correctamente");

        } catch (SaldoInsuficienteException e) {

            // Se registra la excepción original.
            logger.warn("No se pudo realizar la transferencia", e);

            // Se lanza una unchecked exception conservando la causa original.
            throw new TransferenciaException(
                    "La transferencia no pudo completarse",
                    e
            );

        } finally {

            // finally permite registrar la finalización de la operación.
            logger.info("Finalizando operación de transferencia");
        }
    }
}
