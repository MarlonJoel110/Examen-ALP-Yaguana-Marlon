# Casos de Prueba – Sistema AulaLogic

**Estudiante:** [Tu Nombre Completo]  
**Variante:** D (Límite de aprobación = 14)  
**Fecha:** [Fecha de la prueba]

| Caso  | Situación que se comprueba                          | Entrada                                                                 | Resultado Esperado                                                                 | Resultado Obtenido                                                                 | Estado |
|-------|-----------------------------------------------------|-------------------------------------------------------------------------|------------------------------------------------------------------------------------|------------------------------------------------------------------------------------|--------|
| CP01  | Registro correcto de un estudiante                  | Código: E001<br>Nombre: Ana Torres<br>Notas: 15, 18, 12                | Estudiante registrado correctamente. Promedio 15.00 – APROBADO                    | Estudiante registrado correctamente. Promedio 15.00 – APROBADO                    | OK     |
| CP02  | Intento de registrar un código duplicado            | Código: E001 (ya existente)<br>Nombre: Luis Pérez<br>Notas: 10, 12, 14 | Mensaje de error: “El código ya existe.”                                          | Mensaje de error: “El código ya existe.”                                          | OK     |
| CP03  | Calificación fuera del rango permitido              | Nota 1 = 25                                                             | Solicita nuevamente la calificación hasta que esté entre 0 y 20                   | Solicita nuevamente la calificación hasta que esté entre 0 y 20                   | OK     |
| CP04  | Promedio igual al límite de aprobación (14)         | Código: E004<br>Nombre: Carlos López<br>Notas: 14, 14, 14              | Promedio 14.00 – APROBADO                                                         | Promedio 14.00 – APROBADO                                                         | OK     |
| CP05  | Búsqueda de un estudiante existente                 | Código: E001                                                            | Muestra todos los datos del estudiante (código, nombre, notas, promedio, estado)  | Muestra todos los datos del estudiante correctamente                              | OK     |
| CP06  | Búsqueda de un estudiante inexistente               | Código: E999                                                            | Mensaje: “Estudiante no encontrado.”                                              | Mensaje: “Estudiante no encontrado.”                                              | OK     |
| CP07  | Reporte sin estudiantes registrados                 | Lista vacía + opción 4                                                  | Mensaje: “No hay estudiantes registrados. No se puede generar el reporte.”        | Mensaje: “No hay estudiantes registrados. No se puede generar el reporte.”        | OK     |
| CP08  | Guardado y recuperación al reiniciar                | Registrar 3 estudiantes → Guardar → Salir → Volver a ejecutar           | Al iniciar el programa se cargan los 3 estudiantes desde el archivo               | Se cargan correctamente los 3 estudiantes al reiniciar                            | OK     |

## Observaciones

- Todos los casos de prueba fueron ejecutados exitosamente.
- Se verificó el correcto funcionamiento de las validaciones, el cálculo del promedio con división real y la determinación del estado académico según el límite de la Variante D (14).
- El archivo `datos/estudiantes.txt` se crea y actualiza correctamente.