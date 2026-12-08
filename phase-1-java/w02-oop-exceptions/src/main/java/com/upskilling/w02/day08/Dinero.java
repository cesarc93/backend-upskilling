package com.upskilling.w02.day08;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

public record Dinero(BigDecimal cantidad, Currency moneda) {

    public Dinero {
        Objects.requireNonNull(cantidad, "La cantidad no puede ser nula");
        Objects.requireNonNull(moneda, "La moneda no puede ser nula");

        if (cantidad.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }

        cantidad = cantidad.setScale(2, RoundingMode.HALF_UP);
    }

    public static Dinero de (double monto, String codigoMoneda) {
        Objects.requireNonNull(codigoMoneda, "El código de moneda no puede ser nulo");
        Currency monedaCalculada = Currency.getInstance(codigoMoneda.trim().toUpperCase());
        return new Dinero(BigDecimal.valueOf(monto), monedaCalculada);
    }

    public static Dinero cero (Currency moneda) {
        return new Dinero(BigDecimal.ZERO, moneda);
    }

    public Dinero sumar(Dinero otro) {
        validarMismaMoneda(otro);
        return new Dinero(this.cantidad.add(otro.cantidad), this.moneda);
    }

    public Dinero restar(Dinero otro) {
        validarMismaMoneda(otro);
        BigDecimal resultado = this.cantidad.subtract(otro.cantidad);
        if (resultado.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El resultado no puede ser negativo");
        }
        return new Dinero(resultado, this.moneda);
    }

    public Dinero multiplicar(double factor) {
        if (Double.isNaN(factor) || Double.isInfinite(factor) || factor < 0) {
            throw new IllegalArgumentException("El factor debe ser un número positivo válido");
        }
        BigDecimal resultado = this.cantidad.multiply(BigDecimal.valueOf(factor));
        return new Dinero(resultado, this.moneda);
    }

    public boolean esMayorOIgualQue(Dinero otro) {
        validarMismaMoneda(otro);
        return this.cantidad.compareTo(otro.cantidad) >= 0;
    }

    public String formatear() {
        return moneda.getCurrencyCode() + " " + cantidad.toPlainString();
    }

    private void validarMismaMoneda(Dinero otro) {
        Objects.requireNonNull(otro, "El otro monto de dinero no puede ser nulo");
        if (!this.moneda.equals(otro.moneda)) {
            throw new IllegalArgumentException(
                    "No se pueden operar monedas distintas: " + this.moneda + " vs " + otro.moneda
            );
        }
    }
}