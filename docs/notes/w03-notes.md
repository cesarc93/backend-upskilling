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