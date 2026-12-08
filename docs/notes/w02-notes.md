# Week 2, OOP & EXCEPTIONS HANDLING
# Día 6
# **Resumen: Programación Orientada a Objetos (POO) – Java**

### **1. Clases**

Son plantillas o modelos que definen las características (atributos) y comportamientos (métodos) que tendrán los objetos.

### **2. Objetos**

Son instancias creadas a partir de una clase. Cada objeto tiene sus propios valores para los atributos de instancia y puede ejecutar los métodos definidos en su clase.

### **3. Constructores**

Son bloques especiales de código que se ejecutan automáticamente al crear un objeto. Su función principal es inicializar sus atributos.

- Tienen el mismo nombre que la clase.
- No tienen tipo de retorno.
- Pueden recibir parámetros.
- Pueden existir varios constructores mediante la sobrecarga.

### **4.&#x20;**`this`

Es una referencia al objeto actual. Se utiliza principalmente para diferenciar los atributos de los parámetros, acceder a los miembros del objeto y llamar a otros constructores de la misma clase.

### **5.&#x20;**`static`

Es una palabra clave que permite declarar atributos y métodos que pertenecen a la clase y no a cada objeto individual.

- Los atributos estáticos son compartidos por todas las instancias.
- Los métodos estáticos pueden ejecutarse sin crear objetos.
- Se accede a ellos mediante el nombre de la clase.

### **6. Encapsulamiento**

Es un principio de la POO que consiste en proteger los datos internos de una clase y controlar cómo se accede o modifica su información.

Se implementa principalmente mediante:

- `private`: protege los atributos.
- Getters: permiten consultar los valores.
- Setters: permiten modificar los valores de forma controlada.

### **7. Modificadores de acceso**

Son palabras clave que controlan la visibilidad de las clases, atributos, métodos y constructores.

- `public`: accesible desde cualquier paquete.
- `private`: accesible únicamente dentro de la propia clase.
- `protected`: accesible dentro del mismo paquete y desde subclases de otros paquetes, bajo ciertas restricciones.
- *Package-private* (sin modificador): accesible únicamente dentro del mismo paquete.

### **8. Paquetes (*Packages*)**

Son mecanismos que permiten organizar clases e interfaces relacionadas dentro de una estructura lógica.

- `package`: declara el paquete al que pertenece una clase.
- `import`: permite utilizar clases de otros paquetes.
- Facilitan la organización, reutilización y mantenimiento del código.

## **Conceptos clave para recordar**

| Concepto        | Idea principal                    |
| --------------- | --------------------------------- |
| Clase           | Plantilla para crear objetos.     |
| Objeto          | Instancia de una clase.           |
| Constructor     | Inicializa los objetos.           |
| `this`          | Hace referencia al objeto actual. |
| `static`        | Pertenece a la clase.             |
| Encapsulamiento | Protege los datos.                |
| Modificadores   | Controlan el acceso.              |
| Paquetes        | Organizan las clases.             |

**Consejo para tus apuntes:** procura recordar especialmente las diferencias entre clase y objeto, `this` y `static`, y los cuatro niveles de acceso. Son conceptos fundamentales para trabajar con POO en Java.

## Nota Feynman — Día 6 (Clases, Objetos y Encapsulamiento)
   Una clase es como el molde o plano de algo del mundo real, y un objeto es cada pieza individual que fabricas usando ese molde. Al crear un objeto, el constructor se encarga de armarlo con datos válidos desde el primer momento, mientras que las reglas de acceso esconden sus partes internas para que nadie las modifique a la fuerza desde afuera. En lugar de dejar que cualquiera cambie el estado del objeto libremente, solo permitimos hacerlo a través de acciones seguras que revisan que todo tenga sentido. Por último, los elementos compartidos pertenecen al molde completo y no a una sola pieza, permitiendo llevar conteos generales o herramientas comunes sin fabricar objetos extra.

# Día 7
## Resumen general para estudiar

| Concepto | Significado clave |
|---|---|
| Herencia | Una clase adquiere características de otra. |
| `extends` | Permite establecer la herencia entre clases. |
| `super` | Permite acceder a constructores y miembros de la clase padre. |
| Overriding | Una clase hija redefine un método heredado. |
| Overloading | Una clase tiene varios métodos con el mismo nombre y diferentes parámetros. |
| Polimorfismo | Un mismo tipo de referencia permite trabajar con diferentes tipos de objetos. |
| Runtime Polymorphism | El método sobrescrito se selecciona según el objeto real en tiempo de ejecución. |
| Clase abstracta | Clase que no puede instanciarse directamente y puede declarar métodos abstractos. |
| Clase concreta | Clase que puede instanciarse. |
| `Object` | Clase raíz de la jerarquía de clases de Java. |
| `toString()` | Representación textual de un objeto. |
| `equals()` | Comparación lógica entre objetos. |
| `hashCode()` | Código hash de un objeto. <br/>|


## Nota Feynman — Día 7 (Herencia, Polimorfismo y Contrato Object)
   La herencia permite crear tipos especializados a partir de una base común, evitando repetir las mismas reglas y datos en cada clase nueva. Con las clases abstractas definimos un molde incompleto que obliga a cada variante a resolver sus propios detalles a su manera, mientras que el polimorfismo nos deja tratar a todas esas variantes bajo un mismo nombre y que cada una responda según lo que realmente es. Por último, redefinir cómo se comparan y se identifican los objetos asegura que dos instancias con los mismos datos esenciales se reconozcan como equivalentes en cualquier lista o colección.

# Día 08 - Interfaces en JAVA, Composición sobre herencia, enum con comportamientos y clases anidadas.
Interfaces modernas
- default: proporciona una implementación predeterminada.
- static: permite definir métodos pertenecientes a la interfaz.
- private: permite reutilizar código internamente.

Composición sobre herencia
- Permite combinar objetos para construir funcionalidades.
- Utiliza relaciones de tipo «tiene un».
- Favorece la flexibilidad y la separación de responsabilidades.
- Puede utilizar interfaces y delegación.

Enums y clases anidadas
- Los enum pueden tener atributos, constructores y métodos.
- Cada constante representa una instancia específica.
- Las clases anidadas permiten agrupar tipos relacionados.
- Existen clases internas, estáticas, locales y anónimas.

Records
- Simplifican la creación de clases destinadas a almacenar datos.
- Generan automáticamente constructor, accesores y métodos habituales.
- Son superficialmente inmutables.
- No pueden extenderse, pero pueden implementar interfaces.

## NOTA FEYNMAN
Un record es como un recibo impreso: una vez que lo creas con sus datos, ya no se puede tachar ni cambiar, así que cualquier cálculo nuevo genera un recibo distinto. Un enum con comportamiento es como un semáforo inteligente que no solo muestra en qué luz está, sino que también sabe a qué color puede cambiar después. En lugar de que un objeto herede todo de un padre rígido, la composición permite armarlo como piezas de LEGO intercambiables que cumplen un mismo acuerdo (una interfaz), guardando pequeñas estructuras auxiliares adentro cuando solo tienen sentido en ese contexto.
