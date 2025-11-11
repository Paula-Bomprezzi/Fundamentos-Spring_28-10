# Sistema de Gestión de Tareas

PAULA BOMPREZZI 48870

## Descripción del Proyecto

Sistema de gestión de tareas desarrollado con Spring Boot que permite crear, listar, completar y obtener estadísticas de tareas. El proyecto implementa perfiles de configuración para desarrollo y producción, permitiendo diferentes configuraciones según el entorno.

### Funcionalidades

- Crear nuevas tareas con diferentes prioridades (ALTA, MEDIA, BAJA)
- Listar todas las tareas, tareas pendientes o completadas
- Marcar tareas como completadas
- Obtener estadísticas detalladas del progreso
- Validación de límite máximo de tareas según el perfil activo
- Mensajes personalizados según el perfil (dev/prod)

## Tecnologías Utilizadas

- **Java 21**: Lenguaje de programación
- **Spring Boot 3.5.7**: Framework de aplicación
- **Maven**: Herramienta de gestión de dependencias y construcción
- **Spring Data JPA**: Para persistencia de datos
- **Lombok**: Para reducir código boilerplate

## Instrucciones para Clonar y Ejecutar el Proyecto

### Prerrequisitos

- Java 21 o superior instalado
- Maven 3.6 o superior instalado
- Git (para clonar el repositorio)

### Pasos para Ejecutar

1. **Clonar el repositorio**
   ```bash
   git clone <https://github.com/Paula-Bomprezzi/Fundamentos-Spring_28-10.git>
   cd Fundamentos-Spring_28-10
   ```

2. **Compilar el proyecto**
   ```bash
   mvn clean install
   ```

3. **Ejecutar la aplicación**
   ```bash
   mvn spring-boot:run
   ```
   
   O si prefieres ejecutar el JAR:
   ```bash
   java -jar target/tareas-0.0.1-SNAPSHOT.jar
   ```

## Cómo Cambiar entre Profiles (dev/prod)

El proyecto utiliza perfiles de Spring Boot para configurar diferentes entornos. Por defecto, la aplicación se ejecuta con el perfil `dev`.

### Perfil de Desarrollo (dev)

Configuración por defecto con:
- Límite máximo de tareas: 10
- Estadísticas habilitadas
- Logging en nivel DEBUG
- Mensajes de bienvenida personalizados para desarrolladores

### Perfil de Producción (prod)

Configuración para producción con:
- Límite máximo de tareas: 1000
- Estadísticas deshabilitadas
- Logging en nivel ERROR
- Mensajes de bienvenida profesionales

### Métodos para Cambiar el Perfil

**1. Usando argumentos de línea de comandos:**
```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--spring.profiles.active=prod
```

O si ejecutas el JAR:
```bash
java -jar target/tareas-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

**2. Usando variable de entorno:**
```bash
# Windows (PowerShell)
$env:SPRING_PROFILES_ACTIVE="prod"
mvn spring-boot:run

# Linux/Mac
export SPRING_PROFILES_ACTIVE=prod
mvn spring-boot:run
```

**3. Modificando application.properties:**
Edita el archivo `src/main/resources/application.properties` y cambia:
```properties
spring.profiles.active=prod
```

### Archivos de Configuración

- `application.properties`: Configuración principal y perfil activo por defecto
- `application-dev.properties`: Configuración específica para desarrollo
- `application-prod.properties`: Configuración específica para producción




EJEMPLO DE EJECUCIÓN EN MODO DEV:

Hola dev! sigamos desarrollando el proyecto... primero vamos a recordar algunas cosas:
=====================Configuración de la Aplicación=====================
Nombre de la aplicación: Sistema de GestiÃ³n de Tareas
Límite máximo de tareas: 10
Mostrar estadísticas: true
Tareas actuales: 4 / 10
=======================================================================
======================================INICIO======================================

--- Listado de todas las tareas iniciales ---
ID: 1 - tp REDES [Prioridad: MEDIA, Completada: No]
ID: 2 - comprar pan [Prioridad: BAJA, Completada: No]
ID: 3 - arreglar auto [Prioridad: ALTA, Completada: No]
ID: 4 - Buscar vestido [Prioridad: MEDIA, Completada: No]

--- Agregando nueva tarea ---
Tarea: Estudiar Spring Boot guardada con éxito! (ID=5)

--- Listado de tareas pendientes ---
ID: 1 - tp REDES [Prioridad: MEDIA]
ID: 2 - comprar pan [Prioridad: BAJA]
ID: 3 - arreglar auto [Prioridad: ALTA]
ID: 4 - Buscar vestido [Prioridad: MEDIA]
ID: 5 - Estudiar Spring Boot [Prioridad: ALTA]

--- Marcando tarea como completada ---
Tarea tp REDES con id 1 finalizada exitosamente!

--- Estadísticas ---
=====================ObtenerEstadisticas=====================
Total de tareas: 5
Cantidad de Tareas completadas: 1
Cantidad de Tareas pendientes: 4
 --> De las tareas pendientes, tenés: 

       -> 2 con prioridad ALTA 
       -> 1 con prioridad MEDIA 
       -> 1 con prioridad BAJA 
Tu progreso es del 20.0%

--- Listado de tareas completadas ---
ID: 1 - tp REDES [Prioridad: MEDIA]
Hemos terminado! nos vemos en la próxima ejecución
======================================FIN======================================



EJEMPLO DE EJECUCIÓN EN MODO producción:
Bienvenido a TaskManager
======================================INICIO======================================

--- Listado de todas las tareas iniciales ---
ID: 1 - tp REDES [Prioridad: MEDIA, Completada: No]
ID: 2 - comprar pan [Prioridad: BAJA, Completada: No]
ID: 3 - arreglar auto [Prioridad: ALTA, Completada: No]
ID: 4 - Buscar vestido [Prioridad: MEDIA, Completada: No]

--- Agregando nueva tarea ---
Tarea: Estudiar Spring Boot guardada con éxito! (ID=5)

--- Listado de tareas pendientes ---
ID: 1 - tp REDES [Prioridad: MEDIA]
ID: 2 - comprar pan [Prioridad: BAJA]
ID: 3 - arreglar auto [Prioridad: ALTA]
ID: 4 - Buscar vestido [Prioridad: MEDIA]
ID: 5 - Estudiar Spring Boot [Prioridad: ALTA]

--- Marcando tarea como completada ---
Tarea tp REDES con id 1 finalizada exitosamente!

--- Estadísticas ---
Las estadísticas están deshabilitadas en la configuración.

--- Listado de tareas completadas ---
ID: 1 - tp REDES [Prioridad: MEDIA]
Gracias por utilizar TaskManager
======================================FIN======================================



Conclusion del proyecto:
SpringBoot me ha ahorrado mucho tiempo de configuración y ha agilizado el desarrollo. El uso de anotaciones es muy claro y cómdo de usar.