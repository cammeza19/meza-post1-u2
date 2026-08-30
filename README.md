# Exportador de Reportes Académicos - Parte 1: Patrón Creacional

## Decisiones de diseño

### Decisión 1: Patrón Creacional Seleccionado
* **Patrón Elegido:** Abstract Factory.
* **Justificación:** El sistema requiere generar familias de objetos relacionados y dependientes entre sí (encabezado/pie de página y cuerpo del reporte). Abstract Factory garantiza la consistencia de estas familias, evitando la combinación accidental de componentes incompatibles (como mezclar un encabezado PDF con un cuerpo HTML).
* **Alternativa Descartada:** Factory Method. Se descartó porque se enfoca en la creación de un solo tipo de producto a la vez mediante un método de fabricación en subclases. Al requerir múltiples productos interconectados que deben pertenecer a la misma familia visual/tecnológica, Factory Method obligaría a duplicar jerarquías o crear múltiples fábricas independientes sin garantizar la coherencia de la familia completa.

### Decisión 2: Mecanismo de Extensibilidad
* **Mecanismo Elegido:** Registro Dinámico de Fábricas (`ReportFactoryRegistry` usando un mapa de asociaciones `Map<String, ReportFormatFactory>`).
* **Justificación:** Permite cumplir estrictamente con el Principio de Abierto/Cerrado (Open/Closed Principle - OCP). Se pueden inscribir nuevos formatos de exportación (como CSV o Markdown) llamando al método de registro dinámico sin modificar el código interno del registro ni del servicio cliente.
* **Alternativa Descartada:** Estructuras de control condicional (`switch` / `if-else`). Se descartaron porque rompen el principio OCP. Cada vez que se requiera agregar un nuevo formato de reporte, se tendría que modificar directamente el bloque condicional del código existente, aumentando el riesgo de introducir errores y acoplando la lógica de negocio a implementaciones concretas.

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
                        ├── ReportHeaderFooter.java    # Interfaz Producto Encabezado/Pie
                        ├── ReportBody.java            # Interfaz Producto Cuerpo
                        ├── ReportFormatFactory.java   # Interfaz Fábrica Abstracta
                        ├── PdfHeaderFooter.java       # Producto Concreto PDF
                        ├── PdfReportBody.java         # Producto Concreto PDF
                        ├── PdfReportFactory.java      # Fábrica Concreta PDF
                        ├── ExcelHeaderFooter.java     # Producto Concreto Excel
                        ├── ExcelReportBody.java       # Producto Concreto Excel
                        ├── ExcelReportFactory.java    # Fábrica Concreta Excel
                        ├── HtmlHeaderFooter.java      # Producto Concreto HTML
                        ├── HtmlReportBody.java        # Producto Concreto HTML
                        ├── HtmlReportFactory.java     # Fábrica Concreta HTML
                        ├── ReportFactoryRegistry.java # Registro dinámico de fábricas
                        ├── ReportExportService.java   # Servicio orquestador cliente
                        └── Main.java                  # Clase cliente de demostración