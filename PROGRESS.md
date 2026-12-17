
# Progress (day1)

## Actividades completadas

- [x] Crear repositorio en GitHub.
- [x] Crear proyecto local.
- [x] Inicializar Git.
- [x] Configurar rama main.
- [x] Conectar repositorio remoto.
- [x] Crear estructura inicial.
- [x] Configurar .gitignore.
- [x] Configurar proyecto Maven.
- [x] Configurar Docker.

## Actividades pendientes
- [x] Desarrollar primera aplicación Backend.




# Progress (day2)
## Objetivo

- [x] Dominar control de flujo (`if`, `switch` / `switch expressions`, bucles, `break`/`continue`) y lectura con `Scanner`; 
- [x] implementar los 5 programas prácticos de la Semana 1 separando lógica pura de consola y cubriéndola con pruebas unitarias.

## Actividades Pendientes
- [x] Aprender los fundamentos de JUnit 5;
- [x] Aprender a utilizar @Test, assertTrue(),assertFalse() y assertEquals().


# Progress (day3)

## Objetivo
- [ ] Dominar métodos, sobrecarga (*overloading*), alcance (*scope*), recursividad y arreglos 1D/2D.
- [x] Implementar `ArrayUtils`, `MatrixUtils` y `RecursionUtils` separando la lógica pura del CLI (`Day3Cli`) y cubriéndola con pruebas unitarias en JUnit 5.

## Actividades completadas
- [x] Implementar `ArrayUtils` (`reverse`, `rotateRight`, `rotateLeft`, `max` sobrecargado y `mergeSorted`).
- [x] Implementar operaciones de matrices 2D en `MatrixUtils` (`sum` y `transpose`).
- [x] Implementar funciones recursivas en `RecursionUtils` (`factorial`, `fibonacci`, `power` y `gcd`).
- [x] Crear `Day3Cli` para probar las utilidades por consola con `Scanner`.
- [x] Validar límites y casos de error (`IllegalArgumentException` en entradas `null`, vacías o matrices irregulares).

## Actividades pendientes
- [ ] Escribir y ejecutar ≥ 20 pruebas unitarias en JUnit 5 (`ArrayUtilsTest`, `MatrixUtilsTest` y `RecursionUtilsTest`)[cite: 2].
- [x] Verificar compilación y pruebas en verde con `mvn -B -ntp verify`[cite: 2].

# Progress (day4)

## Objetivo
- [ ] Dominar inmutabilidad de `String`, *String Pool*, `StringBuilder`, *wrapper classes*, *autoboxing*, *text blocks* y `equals` vs `==`.
- [X] Implementar `StringKata` (palíndromo, anagrama, contador de palabras, cifrado César, compresión de cadenas y contador de vocales) con sus pruebas unitarias en JUnit 5.

## Actividades completadas
- [X] Estudiar teoría del Día 4 y tomar notas en `docs/notes/w01-notes.md`.
- [X] Implementar la clase `StringKata` con los ejercicios prácticos del día.
- [X] Separar la lógica pura de la entrada/salida en consola (`Scanner`) si aplica.
- [X] Escribir y ejecutar pruebas unitarias en JUnit 5 para `StringKata`.

# Progress (day5)

## Objetivo
- [x] Consolidar los fundamentos de Java de la Semana 1, practicar depuración en el IDE y autoevaluar conceptos clave (`==` vs `equals`, *stack* vs *heap*, *pass-by-value*)
- [x] Construir el mini-proyecto *Student Grade Manager* por consola con pruebas unitarias para cerrar la Semana 1.

## Actividades completadas
- [x] Repasar los temas de la Semana 1 y practicar depuración en IntelliJ (*breakpoints*, *watches*, *step-through* y lectura de *stack traces*)
- [x] Implementar *Student Grade Manager* (arreglos, métodos, validación de entradas y estadísticas) con su suite de pruebas.


# Progress (día 6)
## Objetivo
- [x] Dominar los fundamentos de diseño de clases en Java: constructores, `this`, `static`, encapsulamiento, modificadores de acceso y organización por paquetes
- [x] Modelar 3 clases de dominio (`BankAccount`, `Book` y `Customer`) aplicando buenas prácticas de OOP y cubrirlas con pruebas unitarias en JUnit 5

## Actividades completadas
- [x] Preparar el módulo `phase-1-java/w02-oop-exceptions` en Maven, registrarlo en el `pom.xml` padre y crear `docs/notes/w02-notes.md`
- [x] Estudiar y tomar apuntes sobre clases, objetos, constructores, `this`, `static`, encapsulamiento, modificadores de acceso y paquetes
- [x] Realizar ejercicios prácticos sobre visibilidad entre paquetes, uso de `this` y constructores sobrecargados
- [x] Escribir y ejecutar pruebas unitarias con JUnit 5 para las 3 clases de dominio (incluyendo casos límite e inválidos)

# Progress (Día 7)
## Objetivo
- [ ] Dominar herencia (`extends`), `super`, sobrescritura (*overriding*) vs. sobrecarga (*overloading*), polimorfismo, clases abstractas y métodos heredados de `Object` (`toString`, `equals`, `hashCode`)
- [x] Implementar los módulos/jerarquías de `Figura` y `Nómina` (`Empleado`, `Gerente`, `Desarrollador`) aplicando buenas prácticas de OOP y cubriéndolos con pruebas unitarias en JUnit 5

## Actividades completadas
- [x] Implementar la jerarquía `Figura` (cálculo de área y perímetro con subclases concretas y validación de dimensiones)
- [x] Implementar la jerarquía `nómina` (`Empleado` como clase base con subclases `Gerente` y `Desarrollador`)
- [x] Escribir y ejecutar pruebas unitarias en JUnit 5 para `Figura` y `Nómina`, incluyendo la verificación del contrato `equals`/`hashCode`

# Progress (Día 8)

## Objetivo
- [] Dominar interfaces en Java moderno (`default`, `static`, `private`), composición sobre herencia, *enums* con comportamiento, *nested classes* y `records`.
- [x] Implementar el sistema de pagos con patrón Strategy vía interfaces, el objeto de valor inmutable `Money` y el *enum* `OrderStatus` con sus pruebas unitarias en JUnit 5.

## Actividades completadas
- [x] Diseñar e implementar el objeto de valor inmutable `Money` (y/o `record`) con validaciones.
- [x] Implementar las interfaces y estrategias del sistema de pagos aplicando composición sobre herencia.
- [x] Modelar `OrderStatus` (y clases anidadas si aplica) con comportamiento propio.

# Progress (day9)

## Objetivo
- [x] Dominar el manejo de excepciones en Java: jerarquía, *checked* vs. *unchecked*, `try`/`catch`/`finally`, *multi-catch*, `try-with-resources`, excepciones personalizadas, buenas prácticas y *logging* con SLF4J.

## Actividades completadas

- [x] Crear excepciones personalizadas (`InsufficientFundsException`, `InvalidAmountException`, etc.) y refactorizar `BankAccount`.
- [x] Implementar lector de archivos con `try-with-resources` y registro con SLF4J sin tragar excepciones.

## Día 10
## Actividades
- [x] Estudiar teoría (principios SOLID y patrones *Strategy*, *Factory*, *Builder* y *Singleton*) y tomar notas en `docs/notes/w02-notes.md`.
- [x] Escribir y ejecutar pruebas unitarias en JUnit 5 (incluyendo casos de éxito, error y `assertThrows`) hasta alcanzar **≥ 80 % de cobertura en el dominio**.

## Día 11
## Actividades 
- [x] Estudiar la jerarquía de *Collections*, `List` (`ArrayList` vs. `LinkedList`), `Iterator` y notación *Big-O*.
- [x] Implementar `DynamicArray<T>`, realizar el *benchmark* comparativo de `ArrayList` vs. `LinkedList` (`insert`, `get`, `remove`)
- [x] Resolver 2 problemas *easy* de *arrays* en `katas-dsa/arrays-strings/` y registrarlos en `katas-dsa/README.md`.

## Día 12
## Objetivo y Actividades
- [x] Dominar `Set` (`HashSet`, `LinkedHashSet`, `TreeSet`), `Map` (funcionamiento interno de `HashMap`, *buckets*, *resize*, `TreeMap`) y el contrato/implementación de `hashCode` y `equals`.
- [x] Implementar contador de frecuencia de palabras y detector de duplicados usando `Map` / `Set`.
- [ ] Implementar **LRU cache** con `LinkedHashMap` y escribir pruebas unitarias en JUnit 5 (*happy path*, evicción/LRU y casos límite/error).


