# MI PROGRESO

## Día 1
**Fundamentos y configuración del entorno:** Configuré el repositorio multi-módulo con Java 17 y Maven, y construí los primeros ejercicios de fundamentos con sus pruebas unitarias en JUnit 5. Aprendí qué es Maven, cómo funciona el pom.xml para gestionar dependencias y construir el proyecto, y cómo escribir pruebas en Java. Lo que más se me complicó fue entender Maven y JUnit 5.

## Día 2

**Control de flujo y pruebas unitarias:** Implementé los ejercicios de control de flujo en Java junto con la lectura por consola con `Scanner`, separando la lógica pura de la interacción por CLI para probarla de forma automatizada con JUnit 5. Lo más complicado fue aprender a diseñar clases de lógica aisladas de la consola, a validar casos normales y de error en pruebas unitarias. Aprendí a usar los comandos principales de Maven (`validate`, `test`, `package` y `verify`) junto con la configuración de `junit-jupiter` en el `pom.xml`.*.

## Día 3
**Arreglos, matrices y recursividad:** Construí ArrayUtils (con reverse, rotateRight, rotateLeft, max sobrecargado para int[] y double[], y mergeSorted), MatrixUtils (con sum y transpose), RecursionUtils (con factorial, fibonacci, power y gcd), además de Day3Cli con Scanner y sus pruebas unitarias en JUnit 5. Aprendí a manejar índices y límites en arreglos 1D y 2D, a normalizar rotaciones, a diseñar casos base y recursivos evitando StackOverflowError, y a validar entradas como valores null, arreglos vacíos y matrices irregulares. Lo que me falta por reforzar es revisar casos límite de desbordamiento (overflow), así como seguir practicando recursividad antes de entrar al bloque de DSA.

## Día 4
**Cadenas, wrappers y comparaciones:** Implementé StringKata (con isPalindrome, isAnagram, countWords, caesarCipher, compress y countVowels) junto con sus pruebas unitarias en JUnit 5 (StringKataTest). Aprendí sobre la inmutabilidad de String y el String Pool, cuándo usar StringBuilder en lugar de concatenar cadenas en ciclos. Investigué el uso de wrapper classes, autoboxing/unboxing y text blocks de Java 17. También aprendí la diferencia entre == y .equals() y cómo ajustar aserciones en pruebas unitarias. Lo que más se me complicó fue afinar los casos límite en las pruebas de cifrado César (como desplazamientos negativos o circulares), así como seguir reforzando la validación de entradas nulas y casos borde antes del cierre de la Semana 1