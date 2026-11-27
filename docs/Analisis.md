# Análisis del Sistema AulaLogic

**Estudiante:** Yaguana Manzano Marlon Joel  
**Variante asignada:** D  
**Límite de aprobación:** 14.00  

## 1. Descripción del problema

La Universidad Técnica de Ambato requiere un sistema de consola que permita registrar, consultar, procesar y almacenar las calificaciones de los estudiantes de una asignatura. El sistema debe persistir los datos en un archivo de texto y generar indicadores académicos del curso.

## 2. Análisis de Entrada – Proceso – Salida

### Entrada
- Código del estudiante (String, único, no vacío, sin punto y coma)
- Nombre completo (String, no vacío, sin punto y coma)
- Tres calificaciones (enteros entre 0 y 20)
- Opción del menú (1 a 6)
- Código para búsqueda

### Proceso
- Validación de datos de entrada
- Almacenamiento de estudiantes en un ArrayList
- Almacenamiento de las tres notas en un arreglo unidimensional
- Cálculo de promedio (división real), nota máxima, nota mínima y estado académico
- Búsqueda por código
- Generación de indicadores: total, aprobados, reprobados, promedio general, porcentaje de aprobados, mejor y peor promedio, estudiantes por debajo del promedio general
- Ordenamiento de mayor a menor promedio
- Lectura y escritura del archivo `datos/estudiantes.txt`

### Salida
- Mensajes de confirmación y error
- Listado de estudiantes
- Información detallada de un estudiante buscado
- Reporte académico completo
- Persistencia de datos en archivo

## 3. Arquitectura de clases

| Clase              | Responsabilidad                                      |
|--------------------|------------------------------------------------------|
| Estudiante         | Representa a un estudiante y calcula sus indicadores |
| GestionAcademica   | Administra la lista de estudiantes y genera reportes |
| GestorArchivos     | Encargado de la persistencia (lectura y escritura)   |
| Main               | Controla el menú y el flujo principal del programa   |

## 4. Decisiones de diseño

- Se utilizó un arreglo `int[]` de tamaño 3 para las notas.
- El promedio se calcula con división real (`/ 3.0`) para evitar truncamiento.
- El estado académico se determina con el límite de la **Variante D = 14**.
- Se controla la lista vacía y se evita división por cero en el reporte.
- En caso de empate en máximo o mínimo, se muestra el primero encontrado.
- El archivo se actualiza completamente en cada guardado (sin duplicar registros).