# Programación orientada a objetos en Java

[![CI](https://github.com/chiissuu/java-oop-practices/actions/workflows/ci.yml/badge.svg)](https://github.com/chiissuu/java-oop-practices/actions/workflows/ci.yml) [![Licencia: MIT](https://img.shields.io/badge/licencia-MIT-green)](LICENSE)

Prácticas evaluables de **Programación Orientada a Objetos** de 2º de Ingeniería del Software (curso 2025-2026). Empiezan por la sintaxis básica de Java y avanzan hasta clases, enumerados, colecciones, herencia, clases abstractas e interfaces.

Cada práctica tiene su código, comentado paso a paso, y su memoria en PDF con las capturas de la ejecución.

## Contenido

| Práctica | Código | Memoria | Temas |
| --- | --- | --- | --- |
| Tema 2 · Práctica 1 | [`tema2/practica1`](src/com/utad/poo/tema2/practica1) | [PDF](memorias/tema2-practica1.pdf) | Variables, bucles, entrada con `Scanner`, recursividad |
| Tema 2 · Práctica 2 | [`tema2/practica2`](src/com/utad/poo/tema2/practica2) | [PDF](memorias/tema2-practica2.pdf) | Caracteres y ASCII, cadenas, arrays, matrices y el juego del ahorcado |
| Tema 3 · Práctica 1 | [`tema3/practica1`](src/com/utad/poo/tema3/practica1) | [PDF](memorias/tema3-practica1.pdf) | Clase `Fecha`: constructores sobrecargados, años bisiestos y `Comparable` |
| Tema 3 · Práctica 2 | [`tema3/practica2`](src/com/utad/poo/tema3/practica2) | [PDF](memorias/tema3-practica2.pdf) | Atributos y métodos estáticos, constantes y encapsulación |
| Tema 3 · Práctica 3 | [`tema3/practica3`](src/com/utad/poo/tema3/practica3) | [PDF](memorias/tema3-practica3.pdf) | Juego de cartas con baraja española: `enum`, listas y ordenación |
| Tema 4 · Práctica 1 | [`tema4/practica1`](src/com/utad/poo/tema4/practica1) | [PDF](memorias/tema4-practica1.pdf) | Planificador de procesos por prioridad: herencia y patrón *Null Object* |
| Tema 4 · Práctica 2 | [`tema4/practica2`](src/com/utad/poo/tema4/practica2) | [PDF](memorias/tema4-practica2.pdf) | Figuras geométricas: interfaz, clase abstracta y subclases |
| Tema 4 · Práctica 3 | [`tema4/practica3`](src/com/utad/poo/tema4/practica3) | [PDF](memorias/tema4-practica3.pdf) | Cuentas bancarias: herencia, sobrescritura y registro de cuentas |

## Resumen de cada práctica

### Tema 2 · Fundamentos de Java
- **Práctica 1:**
  - ejemplos de cadenas, constantes y arrays;
  - convertir un bucle `for` en `while`;
  - leer datos del usuario con `Scanner`;
  - dibujar un tablero de 8×8 con bucles anidados;
  - funciones recursivas como el factorial.
- **Práctica 2:**
  - tabla ASCII del abecedario;
  - operaciones con cadenas;
  - clonar un array;
  - multiplicar matrices;
  - un **ahorcado** jugable por consola.

### Tema 3 · Clases y objetos
- **Práctica 1 · `Fecha`:** constructores sobrecargados, días de cada mes con años bisiestos, `toString` y comparación de fechas con `Comparable`.
- **Práctica 2:** cuatro clases pequeñas.
  - `Circulo`: constante `PI` y cálculo del área y la longitud de la circunferencia.
  - `Lampara`: contador privado de instancias.
  - `Operacion`: métodos estáticos.
  - `Persona`: método estático que compara dos objetos.
- **Práctica 3 · Juego de los máximos:**
  - baraja española de 40 cartas (`Carta`, `Palo` y `Mazo`) que se baraja y se reparte;
  - jugadores con su mano de cartas;
  - una partida por rondas en la que gana cada ronda la carta más alta y se cuentan las rondas ganadas.

### Tema 4 · Herencia e interfaces
- **Práctica 1 · Planificador:**
  - una cola de procesos con capacidad máxima, ordenada por prioridad (`enum Prioridad`);
  - subclases `RealTimeProgram` y `BackGroundProgram`;
  - un `NullProcess` único que se devuelve cuando la cola está vacía.
- **Práctica 2 · Figuras:**
  - interfaz `Figure`, que extiende `Comparable`;
  - clase abstracta `GeometricFigure`;
  - `Rectangle` y `Square`, en la que `Square` hereda de `Rectangle`.
- **Práctica 3 · Cuentas bancarias:**
  - `CuentaPersonal` como clase base, con las subclases `CuentaAhorros` (vencimiento e interés) y `CuentaCheque` (números rojos y comisiones);
  - un `RegistroCuentas` para añadir, quitar y buscar cuentas;
  - reutiliza la clase `Fecha` de la práctica 1 del tema 3.

## Compilar y ejecutar

Hace falta Java 21 (o cualquier JDK reciente). Desde la raíz del repositorio:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out com.utad.poo.tema3.practica3.PartidaMaximos
```

Cambia la última línea por la clase con `main` que quieras ejecutar, por ejemplo `com.utad.poo.tema2.practica2.Ahorcado` o `com.utad.poo.tema4.practica1.Scheduler`. También se puede importar la carpeta `src` como proyecto en Eclipse o IntelliJ.

## Licencia

Distribuido bajo la licencia MIT. Consulta el archivo [LICENSE](LICENSE).

## Autor

**Jesús León Romero Atienza**: [github.com/chiissuu](https://github.com/chiissuu)
