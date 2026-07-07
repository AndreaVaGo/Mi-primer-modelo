# Mi primer modelo — Clase Person (Java)

Ejercicio del bootcamp de desarrollo web full stack (Factoría F5) enfocado en el modelado de una entidad en Java, aplicando **TDD (Test Driven Development)** con JUnit 5, Hamcrest y JaCoCo para medir la cobertura de tests.

## 📋 Enunciado

Se requiere modelar el concepto de una persona. Una persona posee:

- Nombre
- Apellido
- Número de documento de identidad
- Año de nacimiento
- Edad (calculada en función de su año de nacimiento)

**Requisitos:**

- La clase debe tener un constructor que inicialice los valores de sus atributos.
- El atributo `edad` se calcula mediante el uso de un método, no se recibe como parámetro.
- No es necesaria salida por terminal (no es una aplicación de consola).
- Se deben realizar tests con un coverage mínimo del 70%.

## 🛠️ Tecnologías utilizadas

- **Java 21**
- **Maven** (gestión de dependencias y construcción del proyecto)
- **JUnit 5** (framework de testing)
- **Hamcrest** (aserciones legibles, `assertThat` + `is(...)`)
- **JaCoCo** (medición de cobertura de código)
- **VS Code** (entorno de desarrollo)

## 📁 Estructura del proyecto

```
mi-primer-modelo/
├── src/
│   ├── main/java/dev/andrea/person/
│   │   └── Person.java
│   └── test/java/dev/andrea/person/
│       └── PersonTest.java
├── assets/
│   ├── person-class-diagram.png
│   └── test-coverage.png
├── pom.xml
├── .gitignore
└── README.md
```

## 🧩 La clase Person

La clase `Person` (paquete `dev.andrea.person`) tiene:

- **5 atributos privados**: `firstName`, `lastName`, `documentNumber`, `birthYear` y `age` (todos `String` excepto `birthYear` y `age`, que son `int`).
- **Un constructor** que recibe `firstName`, `lastName`, `documentNumber` y `birthYear`, y calcula automáticamente la `age` internamente llamando al método `calculateAge()`.
- **Un método `calculateAge()`** que usa `LocalDate.now().getYear()` para obtener el año actual y restarle el año de nacimiento.
- **Getters públicos** para cada atributo (`getFirstName()`, `getLastName()`, `getDocumentNumber()`, `getBirthYear()`, `getAge()`).

No se necesitó ningún setter según el enunciado, ya que los datos se fijan al crear el objeto y no se modifican después.

## 🔴🟢 Proceso de desarrollo (TDD)

El proyecto se desarrolló siguiendo el ciclo **Red-Green** de TDD:

1. Se escribía primero un test que comprobaba el comportamiento esperado de un getter o del cálculo de la edad (fase Red, el test falla porque el código aún no existe).
2. Se implementaba el código mínimo necesario en `Person.java` para que el test pasara (fase Green).
3. Se repetía el ciclo para cada atributo, uno por uno: `firstName` → `lastName` → `documentNumber` → `birthYear` → `age`.

En total se escribieron **5 tests**, uno por cada atributo/comportamiento de la clase.

## ✅ Tests y cobertura

Los tests verifican:

- Que el constructor guarda correctamente cada dato recibido.
- Que cada getter devuelve el valor esperado.
- Que `calculateAge()` calcula correctamente la edad a partir del año de nacimiento y el año actual (usando `LocalDate.now()` para que el test no quede desactualizado con el paso del tiempo).

Se alcanzó un **100% de cobertura** con JaCoCo, superando ampliamente el mínimo del 70% exigido por el enunciado.

![Resultados de los tests y cobertura](assets/test-coverage.png)

Para ejecutar los tests localmente:

```bash
mvn test
```

## 📐 Diagrama de clases

Diagrama UML de la clase `Person`, realizado con draw.io:

![Diagrama de clases de Person](assets/person-class-diagram.png)

## ⚙️ Configuración destacada del proyecto

- **Java 21**: se actualizó `maven.compiler.source` y `maven.compiler.target` en el `pom.xml` (el arquetipo generaba Java 8 por defecto).
- **JaCoCo actualizado a la versión 0.8.11**: la versión original del arquetipo (0.8.4) no era compatible con el formato de bytecode de Java 21 y no lograba analizar ninguna clase.
- **Checkstyle desactivado** (`phase: none`): para que no interfiera con la ejecución de tests mientras se desarrollaba.
- **Umbral de cobertura de JaCoCo** configurado al 70% (`jacoco.unit-tests.limit.instruction-ratio` y `branch-ratio`), de forma que el build de Maven falla si la cobertura cae por debajo de ese mínimo.

## 🔗 Enlace del repositorio

https://github.com/AndreaVaGo/Mi-primer-modelo
