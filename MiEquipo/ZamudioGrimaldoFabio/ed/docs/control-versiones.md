# Memoria Técnica - Sprint 4: Control de versiones individual y documentación técnica

## Apartado 1: Aislamiento funcional con ramas locales (`feature/`)

### 1. Justificación técnica del principio de aislamiento
El desarrollo directo sobre la rama `main` compromete la estabilidad del proyecto entregable.
El uso de ramas de características (`feature/`) permite aislar cambios en progreso, asegurando
que la rama principal siempre compile limpiamente y esté disponible para el cliente.

### 2. Ciclo de vida y nomenclatura aplicada
- **Patrón corporativo:** `feature/nombre-tarea` (minúsculas y guiones).
- **Ramas utilizadas en la sesión:** `feature/modulo-seguridad`, `feature/nivel-acceso-alba`, `feature/nivel-acceso-pau`.

---

## Apartado 2: Gestión y resolución visual de conflictos de fusión

### 1. Origen del conflicto provocado
- **Archivo afectado:** `[Ruta del archivo modificado, ej. src/main/java/.../GeneradorQRCaminas.java]`
- **Rama A (Alba):** Modificó la línea con el valor `RESTRINGIDO`.
- **Rama B (Pau):** Modificó exactamente la misma línea con el valor `SOLO_DOCENTES`.

### 2. Proceso de resolución con el asistente visual
- **Herramienta empleada:** Asistente de fusión de 3 paneles (*Merge Tool*) de IntelliJ IDEA.
- **Decisión técnica adoptada:** Consensuar la integración combinando ambos requisitos.
- **Resultado consolidado en el panel Result:** `RESTRINGIDO_PERSONAL_DOCENTE`.
- **Verificación posterior:** Fusión cerrada sin marcas textuales de conflicto y compilación verificada.

### 3. Diagrama del historial consolidado (Mermaid)

```mermaid
gitGraph
   commit id: "Base inicial"
   branch feature/alba
   branch feature/pau
   checkout feature/alba
   commit id: "Cambio Alba"
   checkout feature/pau
   commit id: "Cambio Pau"
   checkout main
   merge feature/alba id: "Merge Alba"
   merge feature/pau id: "Merge conflicto resuelto"
```

## Apartado 3: Documentación técnica del código con Javadoc

### 1. Clase documentada y contexto de trabajo
- **Clase auditada:** `[Nombre de la clase Java de tu proyecto]`
- **Rama de trabajo activa:** `feature/documentacion-javadoc`

### 2. Elementos documentados y etiquetas aplicadas
| Elemento Java | Visibilidad | Etiquetas Javadoc empleadas | Propósito técnico |
| :--- | :--- | :--- | :--- |
| Clase | `public` | `@author`, `@version` | Identificación del módulo y versión semántica. |
| Constructor | `public` | `@param`, `@throws` | Validación de parámetros de entrada obligatorios. |
| Método `[nombre1]` | `public` | `@param`, `@return` | Contrato de cálculo o verificación de estado. |
| Método `[nombre2]` | `public` | `@param`, `@return`, `@throws` | Lógica de negocio con control de excepciones. |

### 3. Verificación de calidad en el entorno
- **Visualización contextual (Ctrl + Q):** [Confirmar que la ventana Quick Documentation renderiza el formato correctamente].
- **Inspección de código (Code Inspect):** [Indicar si se superó con 0 advertencias o qué discrepancias se corrigieron].

## Apartado 4: Integración secuencial de ramas y documentación externa

### 1. Registro de ramas integradas en `main`
| Rama de trabajo | Contenido incorporado | Tipo de fusión aplicado | Resultado en el IDE |
| :--- | :--- | :--- | :--- |
| `feature/documentacion-javadoc` | Javadoc de la clase principal | Fast-Forward / Merge commit | Integración limpia sin conflictos. |
| `feature/readme` | README.md corporativo en raíz | Merge commit automático | Integración limpia sin colisiones. |

### 2. Estructura aplicada en el README.md corporativo
- **Información de contexto:** Identificación del reto de software y cliente asignado.
- **Requisitos de infraestructura:** Especificación del JDK 21 LTS y Apache Maven 3.9+.
- **Arquitectura de directorios:** Mapa de carpetas respetando el estándar del proyecto.
- **Instrucciones de compilación:** Guía de construcción automatizada mediante Maven.

### 3. Verificación de compilación en `main`
- **Resultado de compilación:** Confirmada satisfactoriamente mediante *Build Project* / Maven compile.
- **Higiene del repositorio:** Ramas temporales eliminadas localmente tras la fusión.


## Apartado 5: Versionado semántico, higiene y release

### 1. Decisión técnica de versión
| Parámetro | Valor asignado | Justificación técnica |
| :--- | :--- | :--- |
| **Versión oficial publicada** | `0.4.0` | Cierre del Sprint 4: incorporación de clases de dominio y Javadoc de API pública. |
| **Identificador SemVer** | Incremento `MINOR` | Ampliación funcional manteniendo compatibilidad hacia atrás. |
| **Etiqueta de Git** | `v0.4.0-sprint4` | Tag anotado con autoría, fecha y mensaje formal de entrega. |

### 2. Informe de higiene técnica del repositorio
| Elemento verificado | Estado de exclusión | Criterio de aseguramiento de calidad |
| :--- | :---: | :--- |
| Directorio `target/` | Conforme | Verificado que ningún binario `.class` está versionado en Git. |
| Configuración local `.idea/` y `*.iml` | Conforme | Parámetros específicos del entorno personal ignorados. |
| Limpieza de ramas temporales | Conforme | Rama `feature/preparar-release` eliminada tras su fusión. |

### 3. Publicación del artefacto distribuible
- **Artefacto empaquetado:** `target/[nombre-proyecto]-0.4.0.jar` mediante `mvn clean package`.
- **Publicación en GitHub Releases:** Release oficial creada asociando la etiqueta `v0.4.0-sprint4` con el archivo `.jar` adjunto como binario descargable.

---

## Apartado 6: Acta de cierre técnico del Sprint 4

| Hito técnico del Sprint 4 | Criterio de evaluación | Estado verificado |
| :--- | :--- | :---: |
| **Aislamiento en ramas** | Uso sistemático de ramas `feature/` para nuevas tareas | Conforme (Git Log) |
| **Resolución de conflictos** | Uso del asistente visual de 3 paneles en IntelliJ IDEA | Conforme (Apartado 2) |
| **Documentación de API** | Javadoc formal con `@param`, `@return` y `@throws` | Conforme (Apartado 3) |
| **Documentación externa** | `README.md` corporativo y `CHANGELOG.md` en raíz | Conforme (Apartado 4) |
| **Release oficial** | Tag anotado `v0.4.0-sprint4` y binario publicado en GitHub | Conforme (Apartado 5) |

- **Desarrollador responsable:** [Nombre del Alumno]
- **Auditor técnico asignado:** [Nombre del Compañero]
- **Dictamen técnico final:** APTO para evaluación trimestral del Sprint 4.
- **Aprendizaje clave del sprint:** [Una frase de síntesis técnica propia].