package com.upskilling.w03;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DetectorDuplicadosTest {

    private final DetectorDuplicados detector = new DetectorDuplicados();

    @Test
    void debeDetectarSiExistenDuplicados() {
        assertTrue(detector.tieneDuplicados(List.of(10, 20, 30, 20)));
        assertFalse(detector.tieneDuplicados(List.of(10, 20, 30, 40)));
    }

    @Test
    void debeDevolverDuplicadosSinRepetirEnOrdenDeAparicion() {
        List<String> entrada = List.of("a", "b", "a", "c", "b", "a");

        List<String> duplicados = detector.encontrarDuplicados(entrada);

        assertEquals(List.of("a", "b"), duplicados);
    }

    @Test
    void debeManejarListasVaciasNulasOConUnElemento() {
        assertFalse(detector.tieneDuplicados(null));
        assertFalse(detector.tieneDuplicados(List.of()));
        assertFalse(detector.tieneDuplicados(List.of("uno")));

        assertTrue(detector.encontrarDuplicados(null).isEmpty());
        assertTrue(detector.encontrarDuplicados(List.of()).isEmpty());
        assertTrue(detector.encontrarDuplicados(List.of("uno")).isEmpty());
    }
}