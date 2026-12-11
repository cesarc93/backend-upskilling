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

# Día 09
# 1. Jerarquía de excepciones
   Las excepciones permiten controlar errores o situaciones inesperadas durante la ejecución de un programa.

En Java, todas las excepciones y errores heredan de Throwable.

Jerarquía principal:
Throwable
├── Error (Unchecked)
└── Exception
├── RuntimeException (Unchecked)
└── Otras excepciones (Checked)


- Throwable: clase base de todos los errores y excepciones.
- Error: representa problemas graves de la JVM, generalmente no recuperables. Ejemplo: OutOfMemoryError.
- Exception: representa situaciones excepcionales que pueden manejarse.
- RuntimeException: representa errores que ocurren durante la ejecución y que no necesitan declararse ni capturarse obligatoriamente. Ejemplo: NullPointerException.

# 2. try / catch / finally y multi-catch
Permiten controlar el flujo del programa cuando ocurre una excepción.
- try: contiene el código que puede generar una excepción.
- catch: captura y maneja la excepción.
- finally: ejecuta instrucciones al abandonar el conjunto try-catch, normalmente para realizar tareas de limpieza.

Multi-catch
Permite capturar diferentes tipos de excepciones en un mismo bloque utilizando |.
```java
try {
    // Operaciones
} catch (IOException | SQLException e) {
    System.out.println("Ocurrió un error");
}
```

# try-with-resources
Es una característica de Java que permite cerrar automáticamente los recursos al terminar el bloque try.

Se utiliza con objetos que implementan AutoCloseable.

Ejemplos de recursos:
- Archivos.
- Lectores y escritores.
- Conexiones a bases de datos.
- Flujos de entrada y salida.

**Métodos importantes:**
- getCause(): obtiene la causa original.
- getMessage(): obtiene el mensaje.
- printStackTrace(): muestra la traza de ejecución.
- getSuppressed(): obtiene las excepciones suprimidas.
  No tragar excepciones silenciosamente
  Consiste en capturar una excepción sin realizar ninguna acción.
# 4. Excepciones personalizadas y SLF4J
Excepciones personalizadas
Son clases creadas por el desarrollador para representar errores específicos de una aplicación.

**Se crean heredando de Exception o RuntimeException.**
``` java
public class SaldoInsuficienteException
        extends Exception {

    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
```
**Para lanzar una excepción se utiliza throw:**

```java
throw new SaldoInsuficienteException(
    "Saldo insuficiente"
);
```
**Para declarar que un método puede generar una excepción se utiliza throws:**
```java
public void retirar(double cantidad)
        throws SaldoInsuficienteException {

    // Operación

}
```

**Diferencia entre throw y throws:**
throw	throws
Lanza una excepción.	Declara excepciones que puede generar un método.
Se utiliza dentro del método.	Se utiliza en la declaración del método.

## SLF4J
Significa Simple Logging Facade for Java.

Es una biblioteca que proporciona una interfaz para registrar eventos, mensajes y errores en aplicaciones Java.

Funciona como una fachada: necesita una implementación compatible, como Logback o Log4j 2.

Niveles de registro:
| Nivel | Método | Uso |
|---|---|---|
| TRACE | `logger.trace()` | Información muy detallada. |
| DEBUG | `logger.debug()` | Depuración. |
| INFO | `logger.info()` | Eventos normales e importantes. |
| WARN | `logger.warn()` | Advertencias. |
| ERROR | `logger.error()` | Errores. |


## Nota tipo Feynman — Día 9
Manejar errores en un programa es como tener un plan de emergencia cuando algo sale mal en el camino: algunas fallas son previsibles y obligan a detenerse o reaccionar de inmediato, mientras que otras surgen por datos inválidos o estados imposibles. Usar bloques limpios y cerrar automáticamente los recursos abiertos evita dejar puertas abiertas o fugas cuando ocurre un fallo, y nunca ocultar un error en silencio permite saber qué pasó realmente. Registrar lo ocurrido con un sistema de logs y crear avisos de error propios del negocio hace que sea mucho más fácil entender y corregir lo que falló.

# Día 10
1. Principios SOLID:
   Son cinco principios de programación orientada a objetos que permiten desarrollar código más organizado, flexible y fácil de mantener.
- SRP (Responsabilidad única): cada clase debe tener una responsabilidad específica y una sola razón para cambiar.
- OCP (Abierto/Cerrado): el código debe permitir agregar nuevas funcionalidades sin modificar constantemente el código existente.
- LSP (Sustitución de Liskov): las clases hijas deben poder sustituir a sus clases padres sin alterar el funcionamiento esperado.
- ISP (Segregación de interfaces): las clases no deben implementar métodos que no necesitan; es mejor utilizar interfaces pequeñas y específicas.
- DIP (Inversión de dependencias): los módulos deben depender de abstracciones y no directamente de implementaciones concretas.

2. Patrones de diseño:
   Son soluciones reutilizables para problemas comunes durante el desarrollo de software.
- Strategy (Estrategia): permite intercambiar diferentes algoritmos o comportamientos sin modificar la lógica principal. Ejemplo: diferentes métodos de pago.
- Factory (Fábrica): centraliza la creación de objetos y evita que el código cliente tenga que conocer todos los detalles de su construcción. Ejemplo: crear diferentes tipos de vehículos.
- Builder (Constructor): permite construir objetos complejos paso a paso, configurando sus atributos de manera independiente. Ejemplo: configurar una computadora.
- Singleton (Instancia única): garantiza que una clase tenga una única instancia compartida dentro de un ámbito determinado. Ejemplo: configuración general de una aplicación.

3. Diferencia entre SOLID y patrones de diseño
- SOLID: proporciona principios y recomendaciones para escribir código de calidad.
- Patrones de diseño: ofrecen soluciones estructuradas a problemas específicos de programación.

