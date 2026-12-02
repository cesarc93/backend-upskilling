# Week 1 – Java Foundations & Tooling 
# Día 1
# W01 - Fundamentos de Java

## JDK, JRE y JVM

- **JVM (Java Virtual Machine):** ejecuta programas Java.
- **JRE (Java Runtime Environment):** contiene la JVM y las bibliotecas necesarias para ejecutar aplicaciones.
- **JDK (Java Development Kit):** contiene el JRE y herramientas para desarrollar aplicaciones Java.

```text
JDK
└── JRE
    └── JVM
```

## Ciclo de compilación y ejecución

```text
Archivo .java
      ↓
    javac
      ↓
Archivo .class (bytecode)
      ↓
      JVM
      ↓
   Ejecución
```

## Tipos primitivos

| Tipo | Ejemplo |
|--------|----------|
| byte | 10 |
| short | 100 |
| int | 1000 |
| long | 1000L |
| float | 3.14f |
| double | 3.14 |
| char |

## Nota Feynman — Día 1 (Maven, pom.xml y JUnit 5):
Imagina que Maven es como un asistente de cocina que toma tus recetas (código Java), consigue los ingredientes que faltan (librerías como JUnit 5) y prepara el plato siguiendo un menú (pom.xml). El pom.xml padre es el menú general de todo el restaurante y el de cada módulo es el detalle de un platillo en particular. JUnit 5 es el probador que revisa cada bocado (@Test) para avisarte si sabe como esperabas o si algo salió mal antes de servirlo.

## Preguntas de repaso:
1. JDK, JRE y JVM: ¿Cuál es la diferencia esencial entre los tres y qué papel cumple cada uno al compilar y ejecutar tu código Java 17?

2. Maven y pom.xml: ¿Para qué sirve el pom.xml padre en la raíz frente al pom.xml del módulo w01-java-foundations, y qué verifica el comando mvn -B -ntp verify?

3. Paquetes y estructura de carpetas: ¿Por qué un archivo con package com.upskilling.w01; debe ubicarse en src/main/java/com/upskilling/w01/ o src/test/java/com/upskilling/w01/ y qué ocurre si no coincide?

4. Tipos primitivos, casting y overflow: ¿Qué ocurre al hacer un casting explícito de un tipo mayor o fuera de rango hacia uno menor (por ejemplo, de double a int o de int a byte), y cómo puedes anticipar un overflow en byte?

5. JUnit 5 y pruebas unitarias: ¿Qué rol cumplen @Test y aserciones como assertEquals o assertThrows al validar tanto el camino feliz como los casos límite o de error?
#
#
# Día 2
# W01: Control de flujo, bucles y Scanner en Java

## 1. Control de flujo

Permite controlar el orden en que se ejecutan las instrucciones de un programa, tomando decisiones según determinadas condiciones.

### 1.1. `if / else`
### 1.2. `switch` tradicional
### 1.3. Switch expressions
Introducidas oficialmente en Java 14, permiten utilizar `switch` para
obtener y asignar directamente un resultado.

Utilizan `->` en lugar de `:` y no necesitan `break`.

``` java
String resultado = switch (nota) {
    case 10 -> "Excelente";
    case 8, 9 -> "Bueno";
    default -> "Necesita mejorar";
};
```

**Diferencia principal:** El `switch` tradicional ejecuta instrucciones,
mientras que las *switch expressions* permiten devolver un valor.

------------------------------------------------------------------------

## 2. Bucles (Loops)

Permiten repetir instrucciones mientras se cumpla una condición o
durante un número determinado de veces.

### 2.1. `for`
### 2.2. `while`
### 2.3. `do-while`
### 2.4. `for-each`

## 3. `break` y `continue`

Son instrucciones que permiten modificar el comportamiento de los
bucles.

### `break`

Interrumpe completamente el bucle o la estructura `switch`.

``` java
if (numero == 5) {
    break;
}
```

### `continue`

Omite la iteración actual y continúa con la siguiente repetición del
bucle.

``` java
if (numero == 3) {
    continue;
}
```

**Diferencia:** - `break`: sale del bucle. - `continue`: salta la
iteración actual.

------------------------------------------------------------------------

## 4. Lectura de entrada con Scanner

`Scanner` es una clase del paquete `java.util` que permite leer datos
introducidos por el usuario, principalmente mediante el teclado.

### 4.1. Importación y creación

``` java
import java.util.Scanner;

Scanner scanner = new Scanner(System.in);
```

### 4.2. Métodos principales
  ----------------- -------------------------
`nextInt()`       Lee números enteros.
`nextDouble()`    Lee números decimales.
`nextFloat()`     Lee valores `float`.
`nextBoolean()`   Lee valores booleanos.
`next()`          Lee una palabra.
`nextLine()`      Lee una línea completa.
`nextLong()`      Lee números `long`.

Al terminar de utilizar el `Scanner`, se puede cerrar con
`scanner.close()`.

------------------------------------------------------------------------
###
**Reforcé el tema de MAVEN**, aprendí que maven es una Herramienta de automatización para compilar, probar, empaquetar y verificar proyectos Java multi-módulo:
- mvn validate: verifica que el proyecto y los pom.xml estén bien configurados.
- mvn test: compila el código y ejecuta las pruebas unitarias.
- mvn package: empaqueta el proyecto en un archivo .jar o .war.
- mvn verify: ejecuta todas las fases anteriores junto con las verificaciones de calidad/integración configuradas (en CI se usa mvn -B -ntp verify para modo no interactivo y salida limpia).

**Sobre JUnit 5** aprendí que es un Framework para escribir y ejecutar pruebas unitarias en Java (**@Test, assertEquals, assertTrue, assertThrows**), cubriendo casos normales (happy path) y casos borde o de error. Para habilitarlo en un módulo Maven, se declara en **pom.xml** con alcance de pruebas (**test**):
## Nota Feynman — Día 2
Controlar el flujo de un programa es decidir qué camino toma según las condiciones y cuántas veces repite una acción, como seguir instrucciones en una receta según lo que tengas en la cocina. Con if y switch eliges entre opciones, mientras que los bucles repiten pasos hasta cumplir una meta o detenerse con break o saltar un turno con continue. Leer datos con Scanner es simplemente escuchar lo que escribe la persona en la pantalla. Separar las reglas del cálculo de esa lectura por pantalla permite probar que las decisiones y cuentas funcionan bien sin tener que teclear a mano cada vez.

## Preguntas de repaso:
1. ¿Cuál es la diferencia entre una switch expression con -> y una con bloque { ... } usando yield? La switch expression con -> devuelve directamente el resultado de una expresión simple en una línea, mientras que un bloque { ... } se usa cuando necesitas ejecutar varias sentencias o validaciones antes de producir el valor, empleando yield para devolver ese valor de la rama sin salir del método completo.
2. ¿Cómo actúan break y continue dentro de un bucle como while o for?break termina y sale por completo del bucle en ese momento, mientras que continue omite el resto de la iteración actual y pasa directamente a la siguiente vuelta del ciclo.
3. ¿Por qué conviene separar la lógica pura de las clases o métodos que usan Scanner?
Porque aislar las reglas o cálculos de la entrada/salida por consola permite probar la lógica de forma rápida, determinista y automatizada con JUnit sin simular teclado manualmente ni depender de la consola.
4. ¿Qué hace mvn verify a diferencia de mvn validate, mvn test y mvn package? mvn validate revisa la configuración del proyecto; mvn test compila y corre las pruebas unitarias; mvn package empaqueta el artefacto (como JAR o WAR); y mvn verify ejecuta las fases anteriores junto con las verificaciones configuradas (el estándar que usa tu flujo de CI con mvn -B -ntp verify).   
5. ¿Para qué sirve <scope>test</scope> al declarar junit-jupiter en el pom.xml?
Indica que la dependencia solo es necesaria para compilar y ejecutar las pruebas y no debe incluirse en el artefacto final de producción.

#
# Día 3

## - Métodos y Sobrecarga (Overloading) en Java
Estructura y firma:
- Un método agrupa lógica reutilizable con modificadores, tipo de retorno, nombre, parámetros y cuerpo.
- La firma solo incluye nombre + tipos y orden de parámetros (no incluye tipo de retorno, modificadores, nombres de parámetros ni throws).

Parámetros y paso por valor:

- Java siempre pasa argumentos por valor.

- En primitivos se pasa una copia del valor; en referencias (objetos/arreglos) se pasa una copia de la referencia (puedes mutar el estado interno del arreglo, pero no reasignar la variable original fuera del método).

Retorno (return):
- Debe devolver un valor compatible con el tipo declarado en todas las rutas (o usar void, con return; opcional para salir antes), cuidando conversiones implícitas (widening) y casting explícito.

Sobrecarga (Method Overloading):
- Varios métodos con el mismo nombre en la misma clase pero distinta firma (cantidad, tipo u orden de parámetros); se resuelve en tiempo de compilación.
- Cambiar solo el tipo de retorno no es válido, y abusar de widening/autoboxing/varargs o null puede causar ambigüedad.
- Distinta de overriding (misma firma en subclase, resuelto en tiempo de ejecución).

## - Alcance (Scope) en Java
El alcance (scope) determina la parte del código donde una variable puede ser utilizada. El ciclo de vida (lifetime) indica cuánto tiempo existe una variable durante la ejecución del programa.
Tipos de alcance
1. Bloque: variable declarada dentro de { }. Solo puede utilizarse dentro de ese bloque (por ejemplo, un if o un for).

2. Método: variable local declarada dentro de un método. Puede utilizarse dentro de su alcance en ese método, pero no desde otros métodos.

3. Clase: variable declarada dentro de una clase y fuera de sus métodos. Se conoce como atributo o campo y puede utilizarse desde distintos métodos, según sus modificadores de acceso.
   Diferencia entre alcance y ciclo de vida
- Alcance: dónde se puede acceder a una variable.
- Ciclo de vida: cuánto tiempo existe una variable.
  Importante: Las variables locales existen durante la ejecución del contexto donde fueron declaradas. Los atributos de instancia existen mientras exista su objeto y las variables static pertenecen a la clase.

En resumen: el alcance controla la visibilidad de las variables y el ciclo de vida determina su duración.

## Recursividad (Recursion) en Java
La recursividad es una técnica de programación en la que un método se llama a sí mismo para resolver un problema mediante partes más pequeñas del mismo problema.
Conceptos principales
1. Caso base (Base Case): condición que detiene las llamadas recursivas y evita que se ejecuten indefinidamente.

2. Llamada recursiva (Recursive Call): cuando un método se llama a sí mismo, generalmente utilizando un problema más pequeño o sencillo.

3. Pila de llamadas (Call Stack): estructura de memoria donde Java almacena las llamadas a los métodos mientras se ejecutan. Al finalizar cada llamada, se libera su espacio en la pila.

4. StackOverflowError: error que ocurre cuando la pila de llamadas se queda sin espacio, generalmente por una recursividad infinita o demasiado profunda.
   
¿Cómo evitar errores?
- Definir siempre un caso base.
- Asegurarse de que cada llamada se acerque al caso base.
- Evitar llamadas recursivas infinitas.
- Controlar la profundidad de la recursividad.
  En resumen: la recursividad permite que un método se llame a sí mismo para resolver problemas. Para funcionar correctamente necesita un caso base, llamadas recursivas que avancen hacia él y un control adecuado de la pila de llamadas.

## Arreglos 1D y 2D (Arrays) en Java
Los arreglos (arrays) son estructuras de datos que permiten almacenar varios elementos del mismo tipo en una sola variable. Cada elemento se identifica mediante un índice que comienza desde 0.
Tipos de arreglos
1. Unidimensionales (1D): almacenan datos en una sola dimensión, como una lista. Utilizan un solo índice.
   int[] numeros = {10, 20, 30, 40};
   System.out.println(numeros[0]); // 10


2. Bidimensionales (2D): almacenan datos en filas y columnas, como una matriz. Utilizan dos índices: uno para la fila y otro para la columna.

   int[][] matriz = {
   {1, 2, 3},
   {4, 5, 6} };

### Conceptos principales
- Declaración: definir el tipo de dato y el nombre del arreglo (int[] numeros).
- Inicialización: asignar valores al arreglo.
- Indexación: acceder a los elementos mediante su posición, comenzando desde 0.
- Recorrido: utilizar ciclos for para acceder a todos los elementos. En matrices 2D se utilizan dos ciclos anidados.

## Fundamentos de JUnit 5
En Java, JUnit 5 es un framework que permite crear y ejecutar pruebas unitarias (Unit Tests) para comprobar que los métodos de un programa funcionan correctamente.

Su objetivo es detectar errores y validar que la lógica del código produzca los resultados esperados.

Una prueba unitaria generalmente tiene tres pasos:
1. Arrange (Preparar): preparar los datos y objetos necesarios.
2. Act (Ejecutar): ejecutar el método que se desea probar.
3. Assert (Verificar): comparar el resultado obtenido con el esperado. 

Anotaciones principales de JUnit 5
- @Test: indica que un método es una prueba.
- @BeforeEach: se ejecuta antes de cada prueba.
- @AfterEach: se ejecuta después de cada prueba.
- @BeforeAll: se ejecuta una vez antes de todas las pruebas.
- @AfterAll: se ejecuta una vez después de todas las pruebas.
- @DisplayName: permite asignar un nombre descriptivo a una prueba.

Métodos de verificación (Assertions)
   Permiten comprobar si los resultados son los esperados.
- assertEquals(esperado, obtenido): comprueba que dos valores sean iguales.
- assertTrue(condicion): comprueba que una condición sea verdadera.
- assertFalse(condicion): comprueba que una condición sea falsa.
- assertNull(valor): comprueba que un valor sea null.
- assertNotNull(valor): comprueba que un valor no sea null.
- assertThrows(): comprueba que se produzca una excepción determinada. 

Ejemplo básico
   
   public class Calculadora {

   public int sumar(int a, int b) {
   return a + b;
   }
   }
#

Clase de prueba con JUnit 5:

import org.junit.jupiter.api.Test;<br>
import static org.junit.jupiter.api.Assertions.*;<br>
public class CalculadoraTest {

    @Test
    public void probarSuma() {

        // Arrange
        Calculadora calc = new Calculadora();

        // Act
        int resultado = calc.sumar(5, 3);

        // Assert
        assertEquals(8, resultado);
    }
}

Si el resultado obtenido es 8, la prueba pasa. Si es diferente, la prueba falla.

## 
 **Construí** ArrayUtils (con reverse, rotateRight, rotateLeft, max sobrecargado para int[] y double[], y mergeSorted), MatrixUtils (con sum y transpose), RecursionUtils (con factorial, fibonacci, power y gcd), además de Day3Cli con Scanner y sus pruebas unitarias en JUnit 5. Aprendí a manejar índices y límites en arreglos 1D y 2D, a normalizar rotaciones, a diseñar casos base y recursivos evitando StackOverflowError, y a validar entradas como valores null, arreglos vacíos y matrices irregulares. Lo que me falta por reforzar es revisar casos límite de desbordamiento (overflow) en factorial y potencia, así como seguir practicando recursividad antes de entrar al bloque de DSA.

## Resumen tipo Feynman — Día 3
Un método es una cajita de instrucciones reutilizable que recibe datos, hace un trabajo y devuelve un resultado, y sobrecargarlo es tener varias versiones con el mismo nombre para distintos tipos o cantidades de datos. Un arreglo es una fila de casillas numeradas (o una cuadrícula si tiene filas y columnas) donde cada posición guarda un valor, mientras que la recursividad es cuando un método se llama a sí mismo con un problema más pequeño hasta llegar a una parada segura (el caso base). Probar todo con JUnit 5 permite comprobar automáticamente que los arreglos, matrices y llamadas recursivas respondan bien incluso en casos límite.

## Preguntas de repaso 
¿Cuál es la diferencia entre sobrecarga (overloading) y sobrescritura (overriding) de métodos en Java?

¿Cómo afecta el alcance (scope) de una variable declarada dentro de un bloque for o if?

¿Por qué toda función recursiva necesita un caso base y qué ocurre si falta o nunca se alcanza?

En una matriz de r filas y c columnas, ¿qué dimensiones tiene su transpuesta y qué índice ocupa el elemento [r][c]?

¿Por qué conviene separar la lógica pura de las clases CLI con Scanner al escribir pruebas unitarias en JUnit 5?

#
#
# Día 4
# W01 String	immutability,	string	pool,	StringBuilder ,	wrapper	classes, autoboxing,	text	blocks,	equals	vs	==

## 1. Inmutabilidad de `String` y *String Pool*

En Java, un objeto `String` es **inmutable**: una vez creado en memoria, su secuencia de caracteres no puede modificarse. Si haces `s = s.toUpperCase()`, no mutas el objeto original; creas un **nuevo** `String` y haces que la referencia `s` apunte a él.

### ¿Por qué es inmutable?
* **Seguridad:** Los `String` se usan en rutas de archivos, conexiones de red, URLs, nombres de clases y parámetros sensibles. Si fueran mutables, podrían alterarse tras validar permisos.
* **Rendimiento y *String Pool*:** Permitir que múltiples referencias compartan el mismo `String` ahorra memoria.
* ***Thread-safety* (seguridad en hilos):** Al no cambiar su estado, pueden compartirse entre hilos sin sincronización ni condiciones de carrera por mutación.
* **Caché de `hashCode()`:** Como el contenido no cambia, su *hash* puede calcularse y reutilizarse con seguridad (clave en estructuras como `HashMap`).

### *String Pool* (o *String Intern Pool*)
Es un área especial en el *Heap* donde Java almacena literales de `String` para reutilizarlos:
* `String a = "java";` → busca `"java"` en el *pool*; si no está, lo crea y guarda su referencia.
* `String b = "java";` → reutiliza exactamente la **misma** instancia del *pool* (`a == b` es `true`).
* `String c = new String("java");` → fuerza la creación de un **nuevo** objeto en el *Heap* fuera del *pool* (aunque su valor sea `"java"`, `a == c` es `false`). Puedes pedir la referencia del *pool* con `c.intern()`.

---

## 2. `StringBuilder` vs concatenación con `String`

Como `String` es inmutable, concatenar cadenas en un bucle (`resultado += palabra;`) crea un nuevo `String` y copia los caracteres previos en cada iteración, generando un coste cuadrático $O(n^2)$ en tiempo y mucha presión sobre el *Garbage Collector*.

* **`StringBuilder`** es **mutable**: mantiene un arreglo interno (`byte[]` en Java modernos) que crece dinámicamente y modifica el contenido en el lugar (*in-place*), logrando concatenaciones en tiempo lineal amortizado $O(n)$.
* **Cuándo usar cada uno:**
  * Concatenaciones simples o en una sola expresión: `+` es claro y el compilador suele optimizarlo.
  * Bucles, construcción dinámica de textos o cadenas grandes: usa `StringBuilder` (especificando capacidad inicial si conoces el tamaño aproximado).
  * Entornos multihilo donde se comparta el constructor: considera `StringBuffer` (sincronizado) o estructuras locales por hilo.

```java
StringBuilder sb = new StringBuilder();
for (String token : partes) {
    sb.append(token).append(", ");
}
String resultado = sb.toString(); 
```
## 3. *Wrapper Classes*, *Autoboxing* / *Unboxing* y trampas comunes

Cada tipo primitivo tiene una clase envolvente (*wrapper*) en `java.lang` para poder tratar valores primitivos como objetos (por ejemplo, dentro de *Generics* o colecciones como `List<Integer>`):

| Primitivo | *Wrapper* | Primitivo | *Wrapper* |
| :--- | :--- | :--- | :--- |
| `byte` | `Byte` | `short` | `Short` |
| `int` | `Integer` | `long` | `Long` |
| `float` | `Float` | `double` | `Double` |
| `char` | `Character` | `boolean` | `Boolean` |

* ***Autoboxing*:** conversión automática de primitivo a *wrapper* (`int x = 5; Integer box = x;` → llama internamente a `Integer.valueOf(5)`).
* ***Unboxing*:** conversión automática de *wrapper* a primitivo (`int y = box;` → llama a `box.intValue()`).

### Trampas frecuentes
1. **`NullPointerException` en *unboxing*:** si un `Integer` es `null` y se hace *unboxing* (por ejemplo, al asignarlo a un `int` o compararlo con `<`/`>`), Java lanza `NullPointerException`.
2. **Caché de *wrappers* y `==`:** `Integer.valueOf(i)` cachea valores en el rango `[-128, 127]` por defecto. Por eso `Integer.valueOf(100) == Integer.valueOf(100)` puede dar `true`, pero `Integer.valueOf(200) == Integer.valueOf(200)` da `false` (son dos objetos distintos). **Usa siempre `.equals()`** para comparar *wrappers*.
3. **Coste oculto en bucles:** hacer *autoboxing* y *unboxing* millones de veces dentro de un bucle crea muchos objetos innecesarios.

---

## 4. *Text Blocks* (Java 17)

Introducidos como característica estándar en Java 15 (y parte de Java 17 LTS), los *text blocks* permiten escribir cadenas multilínea de forma legible sin tener que escapar saltos de línea (`\n`) ni concatenar con `+`:
```` java 
String json = """
{
"service": "backend-upskilling",
"day": 4
}
""";
````

* Delimitados por tres comillas dobles (`"""`), seguidas obligatoriamente de un salto de línea antes del contenido.
* El compilador elimina automáticamente la indentación accidental común según la posición de las comillas de cierre (`"""`).
* Siguen siendo instancias de `java.lang.String` (inmutables y compatibles con métodos como `.formatted(...)` o `.stripIndent()`).

## 5. `==` vs `.equals()`

| Aspecto | `==` | `.equals(Object obj)` |
| :--- | :--- | :--- |
| **¿Qué compara?** | Si dos variables apuntan a la **misma referencia** en memoria (mismo objeto) o si dos primitivos tienen el mismo valor. | La **equivalencia lógica / de contenido** según la implementación de la clase (en `String`, compara carácter por carácter). |
| **En primitivos** | Compara valor (`5 == 5` → `true`). | No aplica (los primitivos no tienen métodos). |
| **En objetos (`String`, `Integer`)** | Compara identidad de referencia. | Compara contenido/valor. |
| **Riesgo de `null`** | Nunca lanza NPE por sí solo. | Lanza `NullPointerException` si se invoca sobre una referencia `null` (`str.equals("a")`). |


# Nota Feynman (Día 4)
Un String no se modifica después de su creación. Para construir textos largos dentro de un bucle, se recomienda utilizar StringBuilder. Asimismo, para comparar si dos textos tienen el mismo contenido, se debe utilizar el método `.equals()` en lugar del operador `==`.

## Preguntas de repaso
¿Por qué new String("abc") == "abc" es false?

¿Qué ocurre en memoria al concatenar un String dentro de un for de 10,000 vueltas?

¿Por qué Integer a = 127, b = 127; a == b puede comportarse distinto que con 200?

¿Cuándo puede lanzar NullPointerException el unboxing automático?

¿Cómo decide un text block qué espacios en blanco iniciales quitar de cada línea?

# Día 5
# **Depuración de código con IntelliJ IDEA (Debugger)**

La **depuración (debugging)** es el proceso de detectar, analizar y corregir errores en un programa. Permite controlar la ejecución del código, observar los valores de las variables y comprender por qué un programa no se comporta como se esperaba.

IntelliJ IDEA cuenta con un depurador que permite detener, inspeccionar y avanzar por el código durante su ejecución.

## **Conceptos principales**

### **1. Breakpoints (puntos de interrupción)**

Son marcas que se colocan en una línea de código para detener temporalmente la ejecución del programa cuando llega a ella.

- Permiten inspeccionar el estado del programa en un punto específico.
- Se colocan desde el margen izquierdo del editor.
- Facilitan identificar dónde comienza un comportamiento incorrecto.

### **2. Variables**

Son los datos que el programa utiliza y almacena durante su ejecución.

- El depurador permite observar sus valores actuales.
- Permite comprobar cómo cambian conforme se ejecutan las instrucciones.
- Ayuda a identificar valores incorrectos.

### **3. Watches**

Son expresiones o variables que seleccionas para vigilar durante la depuración.

- Permiten monitorear valores específicos.
- Pueden evaluar expresiones, operaciones y condiciones.
- Son útiles para verificar cálculos y resultados.

Diferencia: Variables muestra los valores disponibles en el contexto actual; Watches permite seleccionar específicamente qué expresiones deseas observar.

### **4. Step-through (ejecución paso a paso)**

Permite avanzar por el código de manera controlada para comprender el flujo de ejecución.

| Acción                | Función                                                                             |
| --------------------- | ----------------------------------------------------------------------------------- |
| Step Over (F8)        | Ejecuta la línea actual y avanza a la siguiente sin entrar a los métodos invocados. |
| Step Into (F7)        | Entra en un método para inspeccionar su ejecución interna.                          |
| Step Out (Shift + F8) | Termina la ejecución del método actual y regresa a quien lo llamó.                  |
| Run to Cursor         | Ejecuta el programa hasta la línea donde se encuentra el cursor.                    |

### **5. Stack traces (rastreo de la pila de ejecución)**

Es un registro de las llamadas involucradas cuando ocurre una excepción o se genera un rastreo de ejecución.

Permite identificar:

- El tipo de excepción.
- El archivo y la línea donde se señala el problema.
- Los métodos involucrados.
- La secuencia de llamadas que condujo al error.

Importancia: ayuda a localizar el origen de los errores y a reconstruir el flujo de ejecución del programa.

## **Flujo básico de depuración**

1. Ejecutar el programa en modo **Debug**.
2. Colocar **breakpoints** en las líneas que se desean analizar.
3. Inspeccionar las **variables** y agregar **watches**.
4. Avanzar utilizando **Step Over, Step Into y Step Out**.
5. Analizar los **stack traces** si ocurre una excepción.
6. Identificar, corregir y comprobar el error.

**Objetivo:** aprender a identificar y analizar errores de manera autónoma, comprendiendo cómo se ejecuta el código, cómo cambian los datos y dónde se origina un comportamiento inesperado, utilizando las herramientas del depurador de IntelliJ IDEA.

## **Pass-by-value en Java (tipos primitivos)**

Java utiliza **Pass-by-value**, lo que significa que al pasar una variable a un método, se envía una copia de su valor, no la variable original.

**Ejemplo:**

```
int numero = 10;

modificar(numero);

System.out.println(numero); // 10

public static void modificar(int valor) {
    valor = 50;
}
```

Aunque modificamos `valor` dentro del método, `numero` conserva su valor original (`10`), porque son variables independientes.

**¿Cómo modificar el valor original?**

Utilizando `return` para devolver el nuevo valor y reasignarlo:

```
int numero = 10;

numero = modificar(numero);

System.out.println(numero); // 50

public static int modificar(int valor) {
    valor = 50;
    return valor;
}
```

**Conclusión:**

- Java siempre utiliza Pass-by-value.
- Los tipos primitivos pasan una copia de su valor.
- Modificar la copia no afecta a la variable original.
- Para actualizar una variable primitiva desde un método, podemos devolver el nuevo valor con `return` y reasignarlo.
#
## Nota Feynman
Java ejecuta *bytecode* compilado en la JVM usando tipos primitivos y referencias a objetos. Separar la lógica pura de la entrada por consola permite probar el comportamiento automáticamente sin teclear valores a mano cada vez. Depurar con *breakpoints* muestra qué contienen realmente las variables en cada paso en lugar de adivinar solo por la salida.