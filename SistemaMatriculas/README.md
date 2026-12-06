
# Sistema de Gestión de Matrículas Académicas

## Descripción
Este proyecto consiste en un sistema básico para gestionar matrículas académicas. Permite registrar estudiantes, consultar cursos, controlar los cupos disponibles, procesar pagos y enviar notificaciones.

## Funcionalidades principales
- Registrar matrículas de estudiantes.
- Consultar los cupos disponibles de los cursos.
- Evitar matrículas duplicadas.
- Procesar pagos.
- Confirmar matrículas después de realizar el pago.
- Enviar notificaciones a los estudiantes.

## Tecnologías utilizadas
- Java 17.
- Maven.
- JUnit 5.
- Visual Studio Code.

## Estructura del proyecto
- `dominio`: contiene las clases principales del sistema.
- `interfaces`: contiene los contratos para procesar pagos y enviar notificaciones.
- `servicios`: contiene la lógica de las operaciones.
- `excepciones`: contiene los errores personalizados.
- `infraestructura`: contiene las implementaciones de las interfaces.
- `aplicacion`: contiene la clase principal `Main`.

## Requisitos
- Tener instalado Java 17 o superior.
- Tener instalado Maven.

## Ejecución del proyecto

Primero, abrir una terminal en la carpeta principal y ejecutar:

```bash
mvn clean compile
```

Después, ejecutar el programa con:

```bash
java -cp target/classes sistemamatriculas.aplicacion.Main
```

## Ejecución de pruebas

Para ejecutar las pruebas unitarias, utilizar:

```bash
mvn clean test
```

## Datos de ejemplo
El sistema utiliza los siguientes datos para demostrar su funcionamiento:
- Estudiante: Carlos Perez.
- Código de estudiante: EST01.
- Curso: Programacion.
- Código del curso: C01.
- Periodo académico: 2026-2.
- Valor del pago: 150000.

## Distribución del trabajo
El proyecto fue desarrollado de manera individual.

## Autor
JUAN DIEGO PATIÑO RODRIGUEZ.
