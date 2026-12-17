package com.upskilling.w03;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class DetectorDuplicados {

    public <T> boolean tieneDuplicados(List<T> elementos) {
        if (elementos == null || elementos.size() <= 1) {
            return false;
        }

        Set<T> vistos = new HashSet<>();

        for (T elemento : elementos) {
            if (!vistos.add(elemento)) {
                return true;
            }
        }

        return false;
    }

    public <T> List<T> encontrarDuplicados(List<T> elementos) {
        if (elementos == null || elementos.size() <= 1) {
            return Collections.emptyList();
        }

        Set<T> vistos = new HashSet<>();
        Set<T> duplicados = new LinkedHashSet<>();

        for (T elemento : elementos) {
            if (!vistos.add(elemento)) {
                duplicados.add(elemento);
            }
        }

        return new ArrayList<>(duplicados);
    }
}