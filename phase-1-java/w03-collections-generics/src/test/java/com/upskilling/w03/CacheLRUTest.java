package com.upskilling.w03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CacheLRUTest {

    @Test
    void crearCache() {
        CacheLRU<Integer, String> cache = new CacheLRU<>(3);

        assertNotNull(cache);
        assertEquals(0, cache.obtenerTamanio());
    }

    @Test
    void insertarElementos() {
        CacheLRU<Integer, String> cache = new CacheLRU<>(3);

        cache.put(1, "Ana");
        cache.put(2, "Pedro");
        cache.put(3, "Luis");

        assertEquals(3, cache.obtenerTamanio());
        assertEquals("Ana", cache.get(1));
        assertEquals("Pedro", cache.get(2));
        assertEquals("Luis", cache.get(3));
    }

    @Test
    void consultarElementoExistente() {
        CacheLRU<Integer, String> cache = new CacheLRU<>(3);

        cache.put(1, "Ana");

        assertEquals("Ana", cache.get(1));
    }

    @Test
    void consultarClaveInexistente() {
        CacheLRU<Integer, String> cache = new CacheLRU<>(3);

        cache.put(1, "Ana");

        assertNull(cache.get(2));
    }

    @Test
    void eliminarElementoMenosRecientementeUtilizado() {
        CacheLRU<Integer, String> cache = new CacheLRU<>(3);

        cache.put(1, "Ana");
        cache.put(2, "Pedro");
        cache.put(3, "Luis");

        cache.get(1);

        cache.put(4, "Maria");

        assertFalse(cache.contieneClave(2));
        assertTrue(cache.contieneClave(1));
        assertTrue(cache.contieneClave(3));
        assertTrue(cache.contieneClave(4));

        assertEquals(3, cache.obtenerTamanio());
    }

    @Test
    void actualizarOrdenDeAcceso() {
        CacheLRU<Integer, String> cache = new CacheLRU<>(3);

        cache.put(1, "Ana");
        cache.put(2, "Pedro");
        cache.put(3, "Luis");

        cache.get(1);
        cache.get(2);

        cache.put(4, "Maria");

        assertTrue(cache.contieneClave(1));
        assertTrue(cache.contieneClave(2));
        assertFalse(cache.contieneClave(3));
        assertTrue(cache.contieneClave(4));
    }

    @Test
    void actualizarValorDeClaveExistente() {
        CacheLRU<Integer, String> cache = new CacheLRU<>(3);

        cache.put(1, "Ana");
        cache.put(1, "Maria");

        assertEquals("Maria", cache.get(1));
        assertEquals(1, cache.obtenerTamanio());
    }



    @Test
    void rechazarCapacidadCero() {
        assertThrows(IllegalArgumentException.class, () -> new CacheLRU<>(0));
    }

    @Test
    void rechazarCapacidadNegativa() {
        assertThrows(IllegalArgumentException.class, () -> new CacheLRU<>(-1));
    }
}
