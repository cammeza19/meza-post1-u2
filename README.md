# Post-contenido Unidad 2: Patrones Creacionales

## Descripción
Repositorio del post-contenido de la Unidad 2 de Patrones de Diseño de Software - Sexto Semestre. Un único proyecto Maven (`exportador-reportes/`) que resuelve la exportación de reportes académicos en múltiples formatos (Parte 1) y se extiende con configuración compleja y evaluación de Singleton (Parte 2).


## Decisiones de diseño

### Decisión 1: Factory Method vs. Abstract Factory (Parte 1)
* **Patrón Elegido:** Abstract Factory.
* **Justificación:** El sistema requiere generar familias de objetos relacionados y dependientes entre sí (encabezado/pie de página y cuerpo del reporte). Abstract Factory garantiza la consistencia de estas familias, evitando la combinación accidental de componentes incompatibles (como mezclar un encabezado PDF con un cuerpo HTML).
* **Alternativa Descartada:** Factory Method. Se descartó porque se enfoca en la creación de un solo tipo de producto mediante subclases. Al requerir múltiples productos interconectados que deben pertenecer a la misma familia tecnológica, Factory Method obligaría a duplicar jerarquías sin garantizar la coherencia de la familia completa.

### Decisión 2: Mecanismo de extensibilidad de formatos (Parte 1)
* **Mecanismo Elegido:** Registro Dinámico de Fábricas (`ReportFactoryRegistry` usando un mapa de asociaciones `Map<String, Supplier<ReportFormatFactory>>`).
* **Justificación:** Permite cumplir estrictamente con el Principio de Abierto/Cerrado (Open/Closed Principle - OCP). Se pueden inscribir nuevos formatos de exportación (como CSV o Markdown) llamando al método de registro dinámico sin modificar el código interno del registro ni del servicio cliente.
* **Alternativa Descartada:** Estructuras de control condicional (`switch` / `if-else`). Se descartaron porque rompen el principio OCP. Cada vez que se requiera agregar un nuevo formato de reporte, se tendría que modificar directamente el bloque condicional del código existente, aumentando el riesgo de introducir errores y acoplando la lógica de negocio a implementaciones concretas.

### Decisión 3: Builder vs. constructor telescópico vs. setters (Parte 2)
* **Patrón Elegido:** Builder (implementado en `ExportConfig.Builder`).
* **Justificación:** `ExportConfig` posee 1 parámetro obligatorio (`format`) y 8 parámetros opcionales.
  * Se descartó el *constructor telescópico con 9 argumentos* porque dificulta la lectura del código y obliga a recordar un orden estricto de parámetros del mismo tipo.
  * Se descartó la *clase mutable con setters sueltos* porque permite que el objeto quede en un estado a medio configurar e impide centralizar validaciones de consistencia.
  * El patrón Builder resuelve esto mediante una construcción fluida con valores por defecto razonables y ejecutando la validación de estado en `build()` antes de instanciar el objeto.

### Decisión 4: ¿ReportFactoryRegistry necesita ser Singleton? (Parte 2)
* **Conclusión:** NO conviene convertirlo en Singleton clásico.
* **Justificación:**
1. **Identidad de objeto:** El registro no necesita pasarse como objeto, no se inyecta por constructor ni requiere ser sustituido por un mock en pruebas unitarias en esta arquitectura; basta con invocar sus métodos estáticos.
2. **Fuente única de verdad:** El `Map` estático en `ReportFactoryRegistry` ya garantiza un registro único y compartido en toda la JVM sin requerir la infraestructura extra de Singleton (`getInstance()`, constructor privado con guardas, manejo de hilos).
3. **Escenarios futuros:** Si la aplicación evolucionara a un entorno multi-institución (donde cada sede requiere su propio registro de fábricas), convertirlo en Singleton impediría tener múltiples instancias independientes por diseño.

## Herramientas utilizadas
Java 17, Apache Maven, VS Code, Git, GitHub.

## Conclusiones
La implementación de este proyecto permitió comprender la diferencia práctica entre seleccionar un patrón por intuición y fundamentarlo mediante decisiones de arquitectura. Mientras que Abstract Factory garantiza la coherencia entre familias de productos acoplados y Builder simplifica la creación de objetos complejos con validación de estado, el análisis crítico de Singleton demostró que no toda estructura global requiere instanciación única. Evaluar la extensibilidad y el cumplimiento de principios como OCP es esencial para construir software mantenible y escalable.

---

## Estructura del Proyecto

```text
exportador-reportes/
└── src/
    └── main/
        └── java/
            └── com/
                └── patrones/
                    └── u2/
                        ├── GradeRecord.java           # Modelo de datos
                        ├── ExportConfig.java          # Configuración compleja con Builder (Parte 2)
                        ├── ReportHeaderFooter.java    # Interfaz Producto Encabezado/Pie
                        ├── ReportBody.java            # Interfaz Producto Cuerpo
                        ├── ReportFormatFactory.java   # Interfaz Fábrica Abstracta
                        ├── PdfHeaderFooter.java       # Producto Concreto PDF
                        ├── PdfReportBody.java         # Producto Concreto PDF
                        ├── PdfReportFactory.java      # Fábrica Concreta PDF
                        ├── ExcelHeaderFooter.java     # Producto Concreto Excel
                        ├── ExcelReportBody.java       # Producto Concreto Excel
                        ├── ExcelReportFactory.java     # Fábrica Concreta Excel
                        ├── HtmlHeaderFooter.java      # Producto Concreto HTML
                        ├── HtmlReportBody.java        # Producto Concreto HTML
                        ├── HtmlReportFactory.java     # Fábrica Concreta HTML
                        ├── ReportFactoryRegistry.java # Registro dinámico de fábricas
                        ├── ReportExportService.java   # Servicio orquestador cliente
                        └── Main.java                  # Clase cliente de demostración