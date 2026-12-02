## Semana / Tema
**Semana 1 – Fundamentos de Java y herramientas de desarrollo**
## Lo que desarrollé
- Configuré el repositorio Maven multimódulo (`backend-upskilling`), el POM principal, el módulo `w01-java-foundations`, el archivo `.gitignore` y el flujo de CI de GitHub Actions (`mvn -B -ntp verify`).
- Desarrollé programas fundamentales de Java (tipos primitivos, operadores, conversiones de tipos (*casting*) y `var`), ejercicios de control de flujo utilizando lógica pura y pruebas con JUnit 5, utilidades `ArrayUtils` y de recursividad, ejercicios prácticos (*katas*) sobre cadenas de texto y clases envoltorio (*wrappers*), así como el mini proyecto de consola *Student Grade Manager* con sus respectivas pruebas unitarias.
- Agregué notas del módulo, una nota basada en la técnica Feynman, preguntas de repaso y actualicé el seguimiento de mi progreso.
## Criterios para completar la semana
- [x] Todos los laboratorios cuentan con pruebas y `mvn verify` se ejecuta correctamente, sin errores.
- [x] El mini proyecto semanal cumple con los criterios de aceptación.
- [x] Se agregaron notas en `docs/notes`.
- [x] Se agregaron al menos 5 preguntas de entrevista en `docs/interview-qa`.
## Qué fue difícil / qué debo repasar
- Casos extremos (*edge cases*), validación de entradas y valores límite en las pruebas, además de mantener una separación clara entre la lógica pura y las operaciones de entrada/salida por consola utilizando `Scanner`.
- Repasar las diferencias la pila (*stack*) y el montón (*heap*), así como las explicaciones sobre cómo Java pasa los argumentos por valor (*pass-by-value*), para poder explicarlos claramente sin necesidad de consultar mis apuntes.
