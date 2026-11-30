# Laboratorio 4 – POO y Estructuras de Datos

Aplicación de consola en Java con Maven. Lee los estudiantes de un archivo Excel (`.xlsx`) usando Apache POI, convierte cada fila en un objeto `Alumno`, los guarda en un `ArrayList<Alumno>` y los ordena con Selection Sort usando criterios hechos con `Comparator`.

## Datos del estudiante

| Nombre | Carnet | Usuario GitHub |
|--------|--------|----------------|
| Carlos Perla | _(completar)_ | _(completar)_ |

Laboratorio desarrollado de forma individual. Todas las clases, el tablero de GitHub Projects y los commits son de mi autoría.

## Requisitos

- JDK 17 o superior
- Conexión a internet la primera vez (para descargar Apache POI)
- Apache NetBeans, Visual Studio Code (con Extension Pack for Java) o Maven instalado

## Estructura del proyecto

```
Laboratorio4/
├── pom.xml                       # Configuración Maven (Apache POI 5.2.5)
├── data/Alumnos.xlsx             # Archivo Excel de prueba
├── evidencias/                   # Capturas de la ejecución y de GitHub
├── enlaces.txt                   # Enlaces al repositorio, tablero y video
└── src/main/java/com/ufg/laboratorio4/
    ├── Alumno.java               # Clase con los datos del estudiante
    ├── ExcelReader.java          # Lectura del Excel con Apache POI
    ├── ComparadoresAlumno.java   # Comparator por carnet, apellido y promedio
    ├── Ordenamiento.java         # Selection Sort con Comparator
    ├── GestionAlumnos.java       # Manejo del ArrayList<Alumno>
    └── Main.java                 # Menú de opciones
```

## Cómo ejecutar

### Apache NetBeans
1. `File > Open Project` y seleccionar la carpeta `Laboratorio4`.
2. Clic derecho en el proyecto > `Clean and Build`.
3. `Run` (F6).

### Visual Studio Code
1. Instalar la extensión **Extension Pack for Java**.
2. `Archivo > Abrir carpeta` y seleccionar `Laboratorio4` (la carpeta donde está `pom.xml`).
3. Esperar a que abajo diga `Java: Ready`.
4. Abrir `Main.java` y dar clic en `Run`.

### Con Maven desde la terminal
```bash
mvn clean package
java -jar target/Laboratorio4.jar
```

El programa busca el Excel en `data/Alumnos.xlsx`, así que hay que ejecutarlo desde la carpeta del proyecto. También se puede pasar otra ruta como argumento.

## Menú

```
 1. Importar estudiantes desde Excel
 2. Mostrar estudiantes importados
 3. Ordenar por carnet (ascendente)
 4. Ordenar por apellido (ascendente)
 5. Ordenar por promedio (descendente)
 6. Salir
```

Primero se usa la opción 1 para cargar los datos.

## Formato del Excel

Primera hoja, con la primera fila de encabezados:

| Carnet | Nombre | Apellido | Edad | Carrera | Promedio | AnioIngreso |
|--------|--------|----------|------|---------|----------|-------------|

## Evidencias

| Archivo | Contenido |
|---------|-----------|
| `01_importar.png` | Lectura del Excel y creación de 20 objetos Alumno |
| `02_mostrar.png` | Listado de estudiantes importados |
| `03_ordenar_carnet.png` | Ordenamiento por carnet ascendente |
| `04_ordenar_apellido.png` | Ordenamiento por apellido ascendente |
| `05_ordenar_promedio.png` | Ordenamiento por promedio descendente |
| `06_commits.png` | Historial de commits en GitHub |
| `07_projects.png` | Tablero de GitHub Projects |
| `08_acceso_docente.png` | Docente agregado como colaborador |
