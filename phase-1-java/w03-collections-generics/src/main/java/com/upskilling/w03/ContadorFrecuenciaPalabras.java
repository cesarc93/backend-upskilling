package com.upskilling.w03;


import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ContadorFrecuenciaPalabras {

    public Map<String, Integer> contar(List<String> palabras) {
        if (palabras == null || palabras.isEmpty()) {
            return Collections.emptyMap();
        }

        Map<String, Integer> frecuencias = new LinkedHashMap<>();

        for (String palabra : palabras) {
            if (palabra == null) {
                continue;
            }
            String palabraLimpia = palabra.trim().toLowerCase();
            if (palabraLimpia.isEmpty()) {
                continue;
            }
            frecuencias.put(palabraLimpia, frecuencias.getOrDefault(palabraLimpia, 0) + 1);
        }

        return frecuencias;
    }

    public Map<String, Integer> contarDesdeTexto(String texto) {
        if (texto == null || texto.isBlank()) {
            return Collections.emptyMap();
        }

        String textoNormalizado = texto.toLowerCase().replaceAll("[^a-záéíóúüñ0-9\\s]", " ");
        String[] fragmentos = textoNormalizado.trim().split("\\s+");

        Map<String, Integer> frecuencias = new LinkedHashMap<>();

        for (String fragmento : fragmentos) {
            if (!fragmento.isBlank()) {
                frecuencias.put(fragmento, frecuencias.getOrDefault(fragmento, 0) + 1);
            }
        }

        return frecuencias;
    }
}