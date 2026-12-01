# Proyecto-Final-Fundamentos

![](image.png)
# Sistema de Gestión Académica para el Control de Estudiantes y Calificaciones

Proyecto final de la asignatura **Fundamentos de Programación** (Universidad de Caldas). Consiste en una aplicación de consola desarrollada en **Java** para almacenar, consultar, validar y procesar la información académica de estudiantes y sus calificaciones mediante un menú interactivo.

---

## Información General y Herramientas

* **Institución:** Universidad de Caldas
* **Asignatura:** Fundamentos de Programación
* **Modalidad:** Trabajo grupal (4 estudiantes) 
*               - Sofia Noreña 
*               - Jeisson Garcia
*               - Santiago Molano
*               - Isabela Carrillo
*           
* **Lenguaje de programación:** Java
* **Entorno de desarrollo (IDE):** Apache NetBeans
* **Control de versiones:** Git

---

## Descripción y Objetivos

Actualmente, el registro manual de datos personales, asignaturas, calificaciones y resultados académicos dificulta el control y la consulta ágil de la información. Este sistema reemplaza dichos procesos manuales mediante una aplicación estructurada que utiliza variables, constantes, operadores, estructuras condicionales y repetitivas, arreglos y métodos/funciones.

### Objetivos específicos
* Construir un sistema funcional aplicando los conceptos fundamentales de programación.
* Utilizar variables, constantes, operadores y expresiones para el procesamiento de datos.
* Implementar estructuras condicionales para validaciones y toma de decisiones.
* Aplicar estructuras repetitivas para recorrer registros y automatizar cálculos.
* Utilizar arreglos para almacenar y administrar la información del sistema.
* Diseñar funciones o métodos modulares para organizar la lógica del programa.
* Aplicar buenas prácticas de documentación y control de cambios con Git.

---

## Menú Principal del Sistema

El programa opera mediante un menú principal que solicita ingresar una opción del **1 al 8**:

1. **Registrar estudiante.**
2. **Consultar estudiantes.**
3. **Registrar calificaciones.**
4. **Calcular promedio académico.**
5. **Mostrar estudiantes aprobados y reprobados.**
6. **Buscar estudiante.**
7. **Mostrar estadísticas del grupo.**
8. **Salir.**

---

## Flujo de Funcionalidades

### 1. Registrar estudiante
1. Solicita el **código del estudiante**.
2. Verifica si el código ya existe:
   * **Si existe:** informa que el código ya existe y regresa al menú principal.
   * **Si no existe:** solicita **nombre completo**, **edad**, **programa académico** y **número de asignaturas**.
3. Valida si los datos están completos:
   * **Si faltan datos:** muestra el mensaje *"Faltan datos por completar: Registro fallido"* y vuelve al menú.
   * **Si están completos:** guarda el registro, muestra *"Se registró exitosamente"* y regresa al menú.

### 2. Consultar estudiantes
1. Lista todos los estudiantes registrados en el sistema.
2. Muestra para cada uno: **código del estudiante**, **nombre completo**, **edad**, **programa académico** y **número de asignaturas**.
3. Regresa al menú principal.

### 3. Registrar calificaciones
1. Solicita el **código del estudiante**.
2. Solicita el **ID de la asignatura**.
3. Solicita la **nota** correspondiente.
4. Almacena las calificaciones, muestra confirmación (*"Notas guardadas"* / *"Se guardó la nota con éxito"*) y vuelve al menú principal.

### 4. Calcular promedio académico
1. Solicita el **código del estudiante**.
2. Busca las notas registradas asociadas a ese estudiante.
3. Suma todas las notas y divide el resultado entre la cantidad de asignaturas para obtener el **promedio de las asignaturas**.
4. Regresa al menú principal.

### 5. Mostrar estudiantes aprobados y reprobados
1. Recorre los promedios de los estudiantes y evalúa la condición `promedio >= 3` (asumiendo la escala aprobatoria desde 3.0):
   * **Si cumple (`promedio >= 3`):** clasifica al estudiante como **aprobado** y lo agrega a la lista de aprobados.
   * **Si no cumple (`promedio < 3`):** clasifica al estudiante como **reprobado** y lo agrega a la lista de reprobados.
2. Solicita al usuario indicar qué lista desea consultar (**aprobados** o **reprobados**).
3. Regresa al menú principal.

### 6. Buscar estudiante
1. Solicita el **código del estudiante** a consultar.
2. Busca el registro correspondiente y muestra: **código del estudiante**, **nombre completo**, **edad**, **programa académico** y **número de asignaturas**.
3. Regresa al menú principal.

### 7. Mostrar estadísticas del grupo
Despliega las estadisticas de los estudiantes: 
* **Promedio general del grupo:** recorre los estudiantes registrados, obtiene el promedio académico de cada uno, suma todos los promedios y divide entre la cantidad de estudiantes. Muestra el resultado y vuelve al menú.
* **Estudiante con mayor promedio:** recorre la lista de promedios comparando valores hasta encontrar el mayor. Muestra al estudiante con mayor promedio y toda su información, luego vuelve al menú.
* **Estudiante con menor promedio:** recorre la lista de promedios comparando valores hasta encontrar el menor. Muestra al estudiante con menor promedio y toda su información, luego vuelve al menú.
* **Total de estudiantes registrados:** recorre la lista de estudiantes sumando de uno en uno y muestra el total registrado antes de volver al menú.


### 8. Salir
* Finaliza la ejecución del programa.

---

## Estructura del Repositorio (Git)

```text
proyecto-final-fundamentos/
└── src/
|    └── main/
|        └── java/
|            └── universidad/
|                └── SistemaUniversidad.java
│ 
└── README.md
└── imagen.png

