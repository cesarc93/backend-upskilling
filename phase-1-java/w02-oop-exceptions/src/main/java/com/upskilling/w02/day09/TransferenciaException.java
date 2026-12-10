package com.upskilling.w02.day09;

public class TransferenciaException extends RuntimeException {

    public TransferenciaException(String mensaje) {

        super(mensaje);
    }

    // Se conserva la excepción original mediante encadenamiento de causas.
    public TransferenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
