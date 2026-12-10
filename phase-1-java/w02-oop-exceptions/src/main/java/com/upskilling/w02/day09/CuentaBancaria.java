package com.upskilling.w02.day09;

public class CuentaBancaria {

    private double saldo;

    public CuentaBancaria(double saldoInicial) {

        // Se utiliza una unchecked exception para validar un argumento inválido.
        if (saldoInicial < 0) {
            throw new IllegalArgumentException(
                    "El saldo inicial no puede ser negativo"
            );
        }

        this.saldo = saldoInicial;
    }

    public double consultarSaldo() {
        return saldo;
    }

    public void retirar(double cantidad)

            throws SaldoInsuficienteException {

        // Se utiliza una unchecked exception para validar la cantidad.
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor que cero"
            );
        }

        // Se lanza una checked exception cuando no existe saldo suficiente.
        if (cantidad > saldo) {
            throw new SaldoInsuficienteException(
                    "Saldo insuficiente"
            );
        }

        saldo -= cantidad;
    }

    public void depositar(double cantidad) {

        // Se valida que la cantidad del depósito sea positiva.
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor que cero"
            );
        }

        saldo += cantidad;
    }
}
