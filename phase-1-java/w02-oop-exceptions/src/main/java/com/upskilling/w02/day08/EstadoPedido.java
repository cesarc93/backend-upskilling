package com.upskilling.w02.day08;

public enum EstadoPedido {

    PENDIENTE("El pedido ha sido creado y espera pago", true),
    PAGADO("El pago fue confirmado", true),
    ENVIADO("El pedido va en camino al cliente", false),
    ENTREGADO("El pedido fue entregado al cliente", false),
    CANCELADO("El pedido fue cancelado", false);

    private final String descripcion;
    private final boolean cancelable;

    EstadoPedido(String descripcion, boolean cancelable) {
        this.descripcion = descripcion;
        this.cancelable = cancelable;
    }

    public String obtenerDescripcion() {
        return descripcion;
    }

    public boolean sePuedeCancelar() {
        return cancelable;
    }

    public boolean esEstadoFinal() {
        return this == ENTREGADO || this == CANCELADO;
    }

    public boolean puedeCambiarA(EstadoPedido nuevoEstado) {
        if (nuevoEstado == null) {
            return false;
        }

        return switch (this) {
            case PENDIENTE -> nuevoEstado == PAGADO || nuevoEstado == CANCELADO;
            case PAGADO -> nuevoEstado == ENVIADO || nuevoEstado == CANCELADO;
            case ENVIADO -> nuevoEstado == ENTREGADO;
            case ENTREGADO, CANCELADO -> false;
        };
    }

    public EstadoPedido cambiarA(EstadoPedido nuevoEstado) {
        if (!puedeCambiarA(nuevoEstado)) {
            throw new IllegalStateException(
                    "No se puede cambiar el pedido de " + this.name() + " a " + nuevoEstado
            );
        }
        return nuevoEstado;
    }
}