package com.upskilling.w02.day08;

import java.util.Objects;

public interface EstrategiaPago {

    ResultadoPago pagar(Dinero monto);

    String nombreMetodo();

    default boolean soportaMonto(Dinero monto) {
        return monto != null && monto.cantidad().signum() > 0;
    }

    default ResultadoPago procesarConValidacion(Dinero monto) {
        validarMontoObligatorio(monto);
        if (!soportaMonto(monto)) {
            return ResultadoPago.fallido(
                nombreMetodo(),
                "El monto debe ser mayor que cero"
            );
        }
        return pagar(monto);
    }

    static EstrategiaPago sinComision(String nombre, java.util.function.Function<Dinero, String> accion) {
        Objects.requireNonNull(nombre, "El nombre no puede ser nulo");
        Objects.requireNonNull(accion, "La acción no puede ser nula");
        return new EstrategiaPago() {
            @Override
            public ResultadoPago pagar(Dinero monto) {
                String referencia = accion.apply(monto);
                return ResultadoPago.exitoso(nombre, monto, referencia);
            }

            @Override
            public String nombreMetodo() {
                return nombre;
            }
        };
    }

    private void validarMontoObligatorio(Dinero monto) {
        Objects.requireNonNull(monto, "El monto de pago no puede ser nulo");
    }

    record ResultadoPago(boolean exitoso, String metodo, Dinero montoCobrado, String detalle) {

        public static ResultadoPago exitoso(String metodo, Dinero montoCobrado, String referencia) {
            return new ResultadoPago(true, metodo, montoCobrado, "Aprobado · Ref: " + referencia);
        }

        public static ResultadoPago fallido(String metodo, String motivo) {
            return new ResultadoPago(false, metodo, null, "Rechazado · " + motivo);
        }
    }
}