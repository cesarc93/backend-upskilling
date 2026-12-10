package com.upskilling.w02.day09;


public class RegistroOperacion implements AutoCloseable {

    private boolean cerrado = false;

    public boolean estaCerrado() {
        return cerrado;
    }

    // Se implementa close() para liberar automáticamente el recurso.
    @Override
    public void close() {
        cerrado = true;
    }
}
