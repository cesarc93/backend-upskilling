package com.upskilling.w03;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArregloDinamico<T> implements Iterable<T> {

    private static final int CAPACIDAD_PREDETERMINADA = 10;

    private Object[] elementos;
    private int tamanio;

    public ArregloDinamico() {
        this.elementos = new Object[CAPACIDAD_PREDETERMINADA];
        this.tamanio = 0;
    }

    public ArregloDinamico(int capacidadInicial) {
        if (capacidadInicial < 0) {
            throw new IllegalArgumentException("La capacidad inicial no puede ser negativa: " + capacidadInicial);
        }
        this.elementos = new Object[capacidadInicial];
        this.tamanio = 0;
    }

    public void agregar(T elemento) {
        asegurarCapacidad(tamanio + 1);
        elementos[tamanio++] = elemento;
    }

    public void agregar(int indice, T elemento) {
        verificarIndicePosicion(indice);
        asegurarCapacidad(tamanio + 1);

        int cantidadMovida = tamanio - indice;

        if (cantidadMovida > 0) {
            System.arraycopy(elementos, indice, elementos, indice + 1, cantidadMovida);
        }

        elementos[indice] = elemento;
        tamanio++;
    }

    @SuppressWarnings("unchecked")
    public T obtener(int indice) {
        verificarIndiceElemento(indice);
        return (T) elementos[indice];
    }

    @SuppressWarnings("unchecked")
    public T establecer(int indice, T elemento) {
        verificarIndiceElemento(indice);

        T valorAnterior = (T) elementos[indice];
        elementos[indice] = elemento;

        return valorAnterior;
    }

    @SuppressWarnings("unchecked")
    public T eliminar(int indice) {
        verificarIndiceElemento(indice);

        T valorEliminado = (T) elementos[indice];
        int cantidadMovida = tamanio - indice - 1;

        if (cantidadMovida > 0) {
            System.arraycopy(elementos, indice + 1, elementos, indice, cantidadMovida);
        }

        elementos[--tamanio] = null;

        return valorEliminado;
    }

    public int obtenerTamanio() {
        return tamanio;
    }

    public boolean estaVacio() {
        return tamanio == 0;
    }

    public int obtenerCapacidad() {
        return elementos.length;
    }

    public void limpiar() {
        for (int i = 0; i < tamanio; i++) {
            elementos[i] = null;
        }

        tamanio = 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new IteradorArregloDinamico();
    }

    private void asegurarCapacidad(int capacidadMinima) {
        if (capacidadMinima <= elementos.length) {
            return;
        }
        int nuevaCapacidad;

        if (elementos.length==0){
            nuevaCapacidad=CAPACIDAD_PREDETERMINADA;
        } else {
            nuevaCapacidad=elementos.length*2;
        }

        if (nuevaCapacidad < capacidadMinima) {
            nuevaCapacidad = capacidadMinima;
        }

        Object[] nuevosElementos = new Object[nuevaCapacidad];

        System.arraycopy(elementos, 0, nuevosElementos, 0, tamanio);

        this.elementos = nuevosElementos;
    }

    private void verificarIndiceElemento(int indice) {
        if (indice < 0 || indice >= tamanio) {
            throw new IndexOutOfBoundsException(
                    "Índice: " + indice + ", Tamaño: " + tamanio
            );
        }
    }

    private void verificarIndicePosicion(int indice) {
        if (indice < 0 || indice > tamanio) {
            throw new IndexOutOfBoundsException(
                    "Índice: " + indice + ", Tamaño: " + tamanio
            );
        }
    }

    private class IteradorArregloDinamico implements Iterator<T> {

        private int cursor = 0;

        @Override
        public boolean hasNext() {
            return cursor < tamanio;
        }

        @Override
        @SuppressWarnings("unchecked")
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException(
                        "No hay más elementos en el arreglo dinámico"
                );
            }

            return (T) elementos[cursor++];
        }
    }
}