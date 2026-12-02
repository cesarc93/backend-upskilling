# MI PROGRESO

## Día 1
**Fundamentos y configuración del entorno:** Configuré el repositorio multi-módulo con Java 17 y Maven, y construí los primeros ejercicios de fundamentos con sus pruebas unitarias en JUnit 5. Aprendí qué es Maven, cómo funciona el pom.xml para gestionar dependencias y construir el proyecto, y cómo escribir pruebas en Java. Lo que más se me complicó fue entender Maven y JUnit 5.

## Día 2

**Control de flujo y pruebas unitarias:** Implementé los ejercicios de control de flujo en Java junto con la lectura por consola con `Scanner`, separando la lógica pura de la interacción por CLI para probarla de forma automatizada con JUnit 5. Lo más complicado fue aprender a diseñar clases de lógica aisladas de la consola, a validar casos normales y de error en pruebas unitarias. Aprendí a usar los comandos principales de Maven (`validate`, `test`, `package` y `verify`) junto con la configuración de `junit-jupiter` en el `pom.xml`.*.

## Día 3
**Arreglos, matrices y recursividad:** Construí ArrayUtils (con reverse, rotateRight, rotateLeft, max sobrecargado para int[] y double[], y mergeSorted), MatrixUtils (con sum y transpose), RecursionUtils (con factorial, fibonacci, power y gcd), además de Day3Cli con Scanner y sus pruebas unitarias en JUnit 5. Aprendí a manejar índices y límites en arreglos 1D y 2D, a normalizar rotaciones, a diseñar casos base y recursivos evitando StackOverflowError, y a validar entradas como valores null, arreglos vacíos y matrices irregulares. Lo que me falta por reforzar es revisar casos límite de desbordamiento (overflow), así como seguir practicando recursividad antes de entrar al bloque de DSA.

## Día 4
**Cadenas, wrappers y comparaciones:** Implementé StringKata (con isPalindrome, isAnagram, countWords, caesarCipher, compress y countVowels) junto con sus pruebas unitarias en JUnit 5 (StringKataTest). Aprendí sobre la inmutabilidad de String y el String Pool, cuándo usar StringBuilder en lugar de concatenar cadenas en ciclos. Investigué el uso de wrapper classes, autoboxing/unboxing y text blocks de Java 17. También aprendí la diferencia entre == y .equals() y cómo ajustar aserciones en pruebas unitarias. Lo que más se me complicó fue afinar los casos límite en las pruebas de cifrado César (como desplazamientos negativos o circulares), así como seguir reforzando la validación de entradas nulas y casos borde antes del cierre de la Semana 1


# Día 5 - Cierre de semana -
- **Lo que construí:** Configuré la estructura multi-módulo de Maven y el flujo de CI, implementé pequeños programas base en Java, ejercicios de control de flujo con lógica pura y pruebas en JUnit 5, utilidades de `ArrayUtils` y recursividad, katas de cadenas/clases envolventes y el mini-proyecto CLI *Student Grade Manager* con pruebas unitarias.
- **Lo que aprendí:** Cómo estructurar módulos en Maven, separar la lógica pura del dominio de la entrada/salida por consola con `Scanner` para facilitar las pruebas en JUnit 5 y depurar código con *breakpoints*, *watches* y *stack traces*. 
- **Lo que fue más difícil:** Comprender MAVEN  y su relación con JUnti5, además de poner en práctica las pruebas unitarias con el uso de las aserciones y mantener las pruebas deterministas al separar la interacción en consola de la lógica principal.

## Día 6 --REVISAR
**Clases, objetos, encapsulamiento y modificadores:** Construí las clases de dominio `Customer` (con campos `final` y validación en constructores y setters), `Book` (con constructores sobrecargados usando `this` y métodos de estado `borrow` y `returnBook`) y `BankAccount` (con contador `static` de cuentas creadas, método utilitario `static` y operaciones protegidas `deposit` y `withdraw`), junto con sus pruebas unitarias en JUnit 5 (`CustomerTest`, `BookTest` y `BankAccountTest`). Aprendí a proteger el estado interno de los objetos ocultando atributos con `private`, cuándo conviene mantener atributos inmutables frente a mutables, cómo usar `this` y `static` adecuadamente, y cómo implementar `equals`, `hashCode` y `toString` basados en identidad de negocio. Lo que me falta por reforzar es modelar reglas de negocio más complejas entre múltiples objetos y preparar el dominio para reemplazar las excepciones estándar por excepciones personalizadas en el Día 9.

# revisar dia 6 redacción
