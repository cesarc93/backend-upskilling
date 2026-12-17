# Día 11
## 1. Jerarquía de Collections
El Java Collections Framework (JCF) es un conjunto de interfaces y clases que permite almacenar, organizar y manipular grupos de objetos en Java.

Sus principales interfaces son:
- Iterable: permite recorrer elementos mediante iteradores.
- Collection: interfaz principal de las colecciones.
- List: almacena elementos ordenados y permite duplicados.
- Set: almacena elementos únicos, sin duplicados.
- Queue: organiza elementos para su procesamiento.
- Deque: permite insertar y eliminar elementos por ambos extremos.
- Map: almacena información mediante pares clave-valor. No hereda de Collection.
  Algunas de sus implementaciones más conocidas son ArrayList, LinkedList, HashSet, TreeSet, HashMap y ArrayDeque.

## 2. Diferencias entre ArrayList y LinkedList
Aunque ambas implementan la interfaz List, su funcionamiento interno es diferente.

ArrayList

Utiliza un arreglo dinámico para almacenar elementos. Cuando se llena, aumenta su capacidad y copia los elementos al nuevo arreglo.
- Permite acceder rápidamente a los elementos mediante índices.
- Es eficiente para recorrer colecciones.
- Consume menos memoria que LinkedList habitualmente.
- Insertar o eliminar elementos al inicio o en posiciones intermedias requiere desplazar otros elementos.
  LinkedList

Utiliza una lista doblemente enlazada, donde cada elemento se almacena en un nodo que contiene una referencia al elemento anterior y otra al siguiente.
- Permite insertar y eliminar elementos fácilmente en los extremos.
- No necesita redimensionar un arreglo.
- Acceder a elementos mediante índices requiere recorrer los nodos.
- Consume más memoria debido a las referencias adicionales de cada nodo.
  Característica	ArrayList	LinkedList
  Estructura interna	Arreglo dinámico	Lista doblemente enlazada
  Acceso por índice	Rápido	Más lento
  Inserción al inicio	Requiere desplazamientos	Directa
  Eliminación al inicio	Requiere desplazamientos	Directa
  Recorrido	Muy eficiente	Eficiente
  Consumo de memoria	Menor	Mayor


## 3. Funcionamiento de Iterator
Iterator es una interfaz que permite recorrer los elementos de una colección sin necesidad de conocer su estructura interna.

Sus principales métodos son:
- hasNext(): comprueba si existen más elementos.
- next(): devuelve el siguiente elemento.
- remove(): elimina el último elemento devuelto por el iterador.
- forEachRemaining(): ejecuta una acción sobre los elementos restantes.
  Ejemplo:
``` java
Iterator<String> iterator = nombres.iterator();

while (iterator.hasNext()) {
String nombre = iterator.next();
System.out.println(nombre);
}
```

## 4. Eliminación segura de elementos con Iterator
Cuando modificamos directamente una colección mientras la recorremos mediante un ciclo for-each, podemos provocar una excepción llamada ConcurrentModificationException.

Ejemplo incorrecto:
```` java
for (Integer numero : numeros) {
if (numero == 20) {
numeros.remove(numero);
}
}
````


Esto sucede porque el ciclo utiliza internamente un iterador y la modificación directa de la colección puede invalidar su estado.

La solución es utilizar el método remove() del propio iterador:
``` java
Iterator<Integer> iterator = numeros.iterator();

while (iterator.hasNext()) {

    Integer numero = iterator.next();

    if (numero == 20) {
        iterator.remove();
    }
}
````

De esta manera, el iterador controla la eliminación y puede continuar el recorrido correctamente.

Es importante recordar: Iterator.remove() permite eliminar elementos durante el recorrido de manera segura, pero no convierte automáticamente una colección en una estructura segura para múltiples hilos.

## Nota tipo Feynman — Día 11
El Java Collections Framework es como una caja de herramientas para organizar datos: cada estructura tiene una función diferente, algunas permiten elementos repetidos, otras evitan duplicados y otras organizan información mediante claves. Dentro de ellas, ArrayList funciona como una fila de espacios numerados que permite encontrar rápidamente cualquier elemento, mientras que LinkedList funciona como una cadena de vagones conectados que facilita agregar o quitar elementos de los extremos, pero requiere recorrerlos para encontrar uno específico. Por otro lado, Iterator es como una guía que permite recorrer cada elemento sin importar cómo está construida la colección. Si necesitamos eliminar algo durante el recorrido, debemos utilizar su propio método remove() para evitar errores como ConcurrentModificationException.

# Día 12
# **Set, Map, HashMap, TreeMap, equals() y hashCode()**

## **1. Set: conjuntos de elementos únicos**

`Set` es una interfaz de Java que almacena elementos sin permitir duplicados.

Sus tres implementaciones principales son:

| Implementación  | Características                                                | Rendimiento promedio |
| --------------- | -------------------------------------------------------------- | -------------------- |
| `HashSet`       | No garantiza orden. Utiliza una tabla hash.                    | O(1)                 |
| `LinkedHashSet` | Conserva el orden de inserción.                                | O(1)                 |
| `TreeSet`       | Mantiene los elementos ordenados. Utiliza un árbol rojo-negro. | O(log n)             |

**¿Cuándo utilizar cada uno?**

- `HashSet`: cuando importa la unicidad, pero no el orden.
- `LinkedHashSet`: cuando necesitas conservar el orden de inserción.
- `TreeSet`: cuando necesitas mantener los elementos ordenados.

## **2. Map: almacenamiento de clave-valor**

`Map` almacena información mediante pares de clave-valor (*key-value*).

- Las claves son únicas.
- Los valores pueden repetirse.
- Si agregas una clave existente, su valor anterior se reemplaza.

Sus principales implementaciones son:

| Implementación | Características                                             | Rendimiento   |
| -------------- | ----------------------------------------------------------- | ------------- |
| `HashMap`      | No garantiza orden. Utiliza una tabla hash.                 | O(1) promedio |
| `TreeMap`      | Mantiene las claves ordenadas mediante un árbol rojo-negro. | O(log n)      |

## **3. Funcionamiento interno de HashMap**

`HashMap` utiliza una tabla hash para almacenar y recuperar información.

Conceptos importantes:

- **Buckets:** posiciones dentro de la tabla donde se almacenan las entradas.
- **Hashing:** proceso que utiliza `hashCode()` para calcular dónde almacenar una clave.
- **Colisiones:** ocurren cuando diferentes claves terminan en el mismo bucket.
- **Listas enlazadas:** permiten almacenar varias entradas dentro de un mismo bucket.
- **Árboles rojo-negro:** pueden reemplazar las listas cuando existen demasiadas colisiones.
- **Resize:** aumenta la capacidad de la tabla y redistribuye las entradas cuando se supera el umbral establecido.

Configuración predeterminada de `HashMap`:

| Parámetro                           | Valor |
| ----------------------------------- | ----- |
| Capacidad inicial                   | 16    |
| Load factor                         | 0.75  |
| Umbral inicial                      | 12    |
| Capacidad después del primer resize | 32    |

## **4. TreeMap**

`TreeMap` utiliza internamente un árbol rojo-negro (*Red-Black Tree*).

Características:

- Mantiene las claves ordenadas.
- Permite orden natural mediante `Comparable`.
- Permite orden personalizado mediante `Comparator`.
- Sus operaciones principales tienen complejidad O(log n).
- No depende de `hashCode()` para localizar las claves.

## **5. equals() y hashCode()**

Son métodos heredados de `Object` y fundamentales para trabajar con estructuras basadas en hash.

**equals()**

Determina si dos objetos deben considerarse iguales.

Debe cumplir cinco reglas:

1. Reflexividad: un objeto es igual a sí mismo.
2. Simetría: si A es igual a B, B debe ser igual a A.
3. Transitividad: si A es igual a B y B es igual a C, A debe ser igual a C.
4. Consistencia: mientras no cambien los datos relevantes, el resultado debe mantenerse.
5. Comparación con null: cualquier objeto comparado con `null` mediante `equals()` debe devolver `false`.

**hashCode()**

Devuelve un número entero que representa el código hash de un objeto.

Sus reglas principales son:

- Si dos objetos son iguales mediante `equals()`, deben tener el mismo `hashCode()`.
- Dos objetos diferentes pueden compartir el mismo hash.
- El resultado debe mantenerse consistente mientras no cambien los datos relevantes.

**Regla fundamental:**

Si se sobrescribe `equals()`, también se debe sobrescribir `hashCode()`.

# Nota Feynman
Al investigar cómo funcionan Set y Map por dentro, entendí que una tabla hash guarda pares o elementos en cubetas usando un número calculado (hashCode) y revisa si son iguales (equals) cuando coinciden en el mismo espacio, mientras que otras variantes mantienen orden de inserción o de clasificación y equals y hashCode deben ser coherentes para no perder datos. En los ejercicios vi cómo contar palabras o detectar repetidos se vuelve rápido y limpio al aprovechar mapas y conjuntos en lugar de buscar una y otra vez. Finalmente, una caché LRU funciona como una mesa pequeña donde lo que consultas pasa al frente y, al llenarse, sacas lo que llevas más tiempo sin usar, logrando búsquedas y expulsiones rápidas.

#
# Día 13
