# MI PROGRESO
## Week 2 – OOP & Exception Handling
## Día 6
**Clases, objetos, encapsulamiento y modificadores:** Construí las clases de dominio `Customer` (con campos `final` y validación en constructores y setters), `Book` (con constructores sobrecargados usando `this` y métodos de estado `borrow` y `returnBook`) y `BankAccount` (con contador `static` de cuentas creadas, método utilitario `static` y operaciones protegidas `deposit` y `withdraw`), junto con sus pruebas unitarias en JUnit 5 (`CustomerTest`, `BookTest` y `BankAccountTest`). Aprendí a proteger el estado interno de los objetos ocultando atributos con `private`. También aprendí cuándo conviene mantener atributos inmutables frente a mutables.

Lo que más se me dificultó fue comprender para qué sirven `equals()`, `hashCode()` y `toString()`, y cómo sobrescribirlos correctamente. Lo que me falta por reforzar es modelar reglas de negocio más complejas entre múltiples objetos.

## Día 7
**Herencia, polimorfismo, clases abstractas y métodos de `Object`:** 
Construí dos jerarquías de dominio dentro de `w02-oop-exceptions`: el módulo de figuras (`Figura` como clase abstracta con `Circulo` y `Rectangulo`) y el módulo de nómina (`X_Empleado` con las subclases `X_Gerente` y `X_Desarrollador`), junto con sus respectivas pruebas unitarias en JUnit 5 (`FiguraTest` y `X_NominaTest`). Aprendí a reutilizar validaciones y constructores de la clase padre con `super`, a aplicar polimorfismo sobre colecciones de tipos base, a distinguir entre sobrescritura y sobrecarga. Lo que más se me complicó fue a implementar y verificar el contrato de `equals`, `hashCode` y `toString`. Lo que me falta por reforzar es cuidar la simetría de `equals` en jerarquías con herencia.

# Día 8
**Interfaces, composición sobre herencia, enums, clases anidadas y records:** Construí el objeto de valor inmutable `Dinero` (como `record` con validaciones y operaciones seguras), el `enum` con comportamiento `EstadoPedido` (con reglas de cancelación y transiciones de estado válidas) y el sistema de pagos basado en el patrón Strategy mediante la interfaz `EstrategiaPago` (incluyendo métodos `default`, `static`, `private` y el `record` anidado `ResultadoPago`), sus implementaciones `PagoTarjeta` y `PagoEfectivo`, y la clase `ProcesadorPago` aplicando composición, junto con sus pruebas unitarias en JUnit 5 (`DineroTest`, `EstadoPedidoTest` y `ProcesadorPagoTest`). Aprendí a diseñar valores inmutables con `records`, a encapsular reglas y transiciones dentro de un `enum`. Lo que se me complicó fue definir contratos flexibles en interfaces modernas y a combinar objetos mediante composición para cambiar comportamientos en tiempo de ejecución. También tuve complicaciones para comprender las clases `record`, las clases que usan composición sobre herencia y cómo implementarlas junto con las interfaces.

# Día 9
**Manejo de excepciones en Java, excepciones personalizadas y logging:** Investigué la jerarquía de excepciones de Java (`Throwable`, `Error`, `Exception` y `RuntimeException`), las diferencias entre *checked* y *unchecked exceptions* y los criterios para elegir cada una. Practiqué el manejo de excepciones mediante `try`, `catch`, `finally` y *multi-catch*, así como la liberación automática de recursos utilizando `try-with-resources` y la interfaz `AutoCloseable`. También aprendí a crear excepciones personalizadas.  Lo que se me complicó fue comprender el funcionamiento del encadenamiento de excepciones, la diferencia entre `throw` y `throws`, y cómo integrar `try-with-resources`, `AutoCloseable` y los bloques `finally` en una misma operación. También tuve algunas dificultades para distinguir cuándo utilizar excepciones verificadas y no verificadas, cómo controlar el flujo de ejecución ante fallos.

# Día 10
**Investigación: Principios SOLID y patrones de diseño**

Investigué los cinco principios SOLID (Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation y Dependency Inversion), comprendiendo su importancia para desarrollar software modular, flexible y fácil de mantener. También analicé ejemplos concretos de cada principio, los problemas que buscan evitar y sus beneficios en el diseño de aplicaciones. Además, investigué los patrones de diseño Strategy, Factory, Builder y Singleton, identificando sus características. 

