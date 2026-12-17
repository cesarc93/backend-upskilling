# MI PROGRESO
## Week 3- Collections - Generics
# Día 11

**Jerarquía de Collections en Java, estructuras de datos, genéricos e iteradores:** Investigué la jerarquía de interfaces del Framework Collections de Java (`Iterable`, `Collection`, `List`, `Set`, `Queue`, `Deque` y `Map`), sus diferencias y las principales implementaciones de las estructuras: `ArrayList` y `LinkedList`. También estudié el funcionamiento de los iteradores mediante `Iterator`, sus métodos `hasNext()` y `next()`, y la importancia de utilizarlos para recorrer colecciones. Como parte de los ejercicios prácticos, desarrollé una estructura de datos genérica llamada ArregloDinamico<T>, implementando operaciones para agregar, insertar, consultar, modificar y eliminar elementos, así como el crecimiento automático de su capacidad, la validación de índices y el recorrido mediante iteradores.
También practiqué conceptos como interfaces, clases internas, casting, `System.arraycopy()` y las pruebas unitarias con JUnit.

Lo que se me complicó fue comprender el funcionamiento interno de algunas estructuras de datos y la relación entre `Iterable` e `Iterator`. En la parte práctica, tuve dificultades para comprender cómo se administra la capacidad del arreglo dinámico, cómo se desplazan los elementos al insertar en una posición específica,  y por qué es necesario realizar conversiones de tipos al trabajar con arreglos genéricos. 

# Día 12
**Colecciones en Java, estructuras de datos, genéricos, iteradores y detección de duplicados:** Investigué las principales interfaces y estructuras de datos del Framework Collections de Java, profundizando en las diferencias entre `Set`, `HashSet`, `LinkedHashSet` y `TreeSet`. También estudié el funcionamiento interno de `Map`, especialmente `HashMap` y `TreeMap`, incluyendo conceptos como *hashing*, *buckets*, colisiones, redimensionamiento (*resize*) y el uso de árboles rojo-negro para gestionar determinadas colisiones.  Como parte de los ejercicios prácticos, desarrollé métodos para detectar elementos duplicados en listas utilizando conjuntos (`Set`), así como para obtener los duplicados sin repetirlos y conservando el orden de aparición mediante estructuras como `LinkedHashSet`. 

Lo que se me complicó fue comprender el funcionamiento interno de las colecciones basadas en hashing, especialmente cómo se calculan los índices, cómo se producen las colisiones, cómo se distribuyen los elementos en los *buckets* y en qué momento se realiza un *resize*. También tuve algunas dificultades para comprender al cien por ciento las estructuras  de datos de Collections.

# Día 13