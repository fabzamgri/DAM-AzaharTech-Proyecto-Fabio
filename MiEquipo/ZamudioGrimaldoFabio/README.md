## 📋 Sprint Backlog 1 (14 sep - 2 oct) — Estado final: 100% COMPLETADO

### Módulo: Entornos de Desarrollo (ED)
- [x] Configuración de OpenJDK 21 e IntelliJ IDEA Community (`ed`)
- [x] Elaboración de memoria técnica de marco Scrum y ciclo de vida (`ed`)
- [x] Práctica del flujo de Git de 3 estados y estándar Conventional Commits
- [x] Auditoría de limpieza e higiene técnica con `.gitignore` consolidado
- [x] Etiquetado formal de release `v0.1.0-sprint1` publicado en GitHub

### Módulo: Programación (PR)
- [x] Declaración de variables y tipos primitivos de datos (`pr`)
- [x] Operadores aritméticos, expresiones y conversiones de tipo (*casting*)
- [x] Programa secuencial completo del Reto 1 integrado con `printf`

### Módulo: Proyecto Intermodular (PI)
- [x] Documento de especificación del reto y registro ético de IA (`pr/src/main`)
- [x] Diagrama de bloques funcional y viabilidad técnica (`pr/src/main`)
- [x] Dossier técnico final y preparación de la Demo v0.1





# [Nombre del Proyecto] — AzaharTech

> Incremento de software correspondiente al **Sprint 4 (Semana 11)**.  
> Módulo desarrollado para el cliente **IES El Caminàs**.

---

## 1. Descripción del proyecto
[Breve descripción de 3 o 4 líneas resumiendo el problema que resuelve la aplicación y sus características principales].

## 2. Requisitos de entorno
- **Java Development Kit:** OpenJDK 21 LTS.
- **Herramienta de construcción:** Apache Maven 3.9+.
- **Entorno de desarrollo:** IntelliJ IDEA Community / Ultimate 2026.2+.

## 3. Estructura del repositorio
```text
azahartech/tu-equipo/tus-apellidos-nombre/
├── README.md                          <-- Portal técnico de aterrizaje
├── pom.xml                            <-- Descriptor Maven y dependencias
├── .gitignore                         <-- Exclusión de target/ y temporales
├── ed/
│   └── docs/
│       ├── marco-scrum.md             <-- Documentación Sprint 1
│       ├── viaje-codigo.md            <-- Documentación Sprint 2
│       ├── ciclo-error.md             <-- Documentación Sprint 3
│       └── control-versiones.md       <-- Documentación Sprint 4
└── src/
    └── main/
        └── java/                      <-- Código fuente con Javadoc formal


## 4. Compilación y generación técnica
Para construir y verificar el software de forma automatizada mediante Maven:


# Limpiar binarios y compilar el código fuente
mvn clean compile

# Generar el portal web estático de Javadoc
mvn javadoc:javadoc


## 5. Realiza el commit en la rama: pulsa **`Ctrl + K`**, marca `README.md` y confirma con el mensaje:  
   `docs(readme): anadido portal tecnico corporativo del proyecto`.                <-- Código fuente con Javadoc formal