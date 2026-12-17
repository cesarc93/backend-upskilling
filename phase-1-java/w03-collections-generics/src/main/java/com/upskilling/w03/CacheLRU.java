package com.upskilling.w03;

import java.util.LinkedHashMap;
import java.util.Map;

public class CacheLRU<Key, Value> extends LinkedHashMap<Key, Value> {

    private final int capacidad;

    public CacheLRU(int capacidad) {
        super(validarCapacidad(capacidad), 0.75f, true);
        this.capacidad = capacidad;
    }

    private static int validarCapacidad(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException(
                    "La capacidad debe ser mayor que cero."
            );
        }

        return capacidad;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<Key, Value> elementoMasAntiguo) {
        return size() > capacidad;
    }

    public boolean contieneClave(Key clave) {
        return containsKey(clave);
    }

    public int obtenerTamanio() {
        return size();
    }
}
