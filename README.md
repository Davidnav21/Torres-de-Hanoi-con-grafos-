# Torres de Hanoi — Grafo de Estados

Juego de escritorio de las Torres de Hanoi, escrito en Java con interfaz gráfica (Swing), cuya estructura de datos principal es un **grafo**: cada configuración del tablero es un vértice y cada movimiento legal de un disco es una arista. Validar un movimiento del jugador equivale a comprobar si existe una arista en el grafo; resolver el rompecabezas automáticamente equivale a calcular el camino más corto (BFS) entre el estado actual y el estado meta.

**Repositorio:** https://github.com/Davidnav21/Torres-de-Hanoi-con-grafos-


## Contenido del repositorio

```
torres-hanoi-grafo/
├── Estado.java             # Vértice del grafo: una configuración del tablero
├── GrafoEstados.java       # El grafo: genera vecinos (aristas) y hace BFS
├── PanelTablero.java       # Vista: dibuja el tablero y captura los clics
├── VentanaHanoi.java       # Controlador: conecta el grafo con la vista
├── TorresHanoiGrafo.java   # Punto de entrada (main)
├── Informe_TorresHanoiGrafo.docx  # Informe del proyecto (Análisis y Diseño OO)
└── README.md
```

## Requisitos previos

- **JDK (Java Development Kit) 11 o superior.** El proyecto solo usa Swing y colecciones del propio JDK, sin dependencias externas.
  - Verifica si ya lo tienes instalado:
    ```bash
    java -version
    javac -version
    ```
  - Si no tienes JDK instalado:
    - **Windows / macOS / Linux (recomendado):** descarga e instala [Eclipse Temurin](https://adoptium.net/) (JDK 17 LTS o superior).
    - **Windows (winget):** `winget install EclipseAdoptium.Temurin.17.JDK`
    - **macOS (Homebrew):** `brew install openjdk@17`
    - **Ubuntu / Debian:** `sudo apt update && sudo apt install openjdk-17-jdk`
    - **Fedora:** `sudo dnf install java-17-openjdk-devel`
- **Git** (para clonar el repositorio). [Descargar Git](https://git-scm.com/downloads).
- Un entorno con **interfaz gráfica** (el proyecto usa Swing, por lo que no puede ejecutarse en un servidor puramente headless sin un servidor X / escritorio).

No se requiere ningún gestor de dependencias (Maven/Gradle): el proyecto compila directamente con `javac`.

## Instalación y configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/Davidnav21/Torres-de-Hanoi-con-grafos-
cd Torres-de-Hanoi-con-grafos-
```

### 2. Compilar el proyecto

```bash
javac *.java
```

Esto compilará las 5 clases (`Estado`, `GrafoEstados`, `PanelTablero`, `VentanaHanoi`, `TorresHanoiGrafo`) y generará los archivos `.class` correspondientes en la misma carpeta.

### 3. Ejecutar el juego

```bash
java TorresHanoiGrafo
```

Se abrirá la ventana del juego. Desde ahí puedes:

- Elegir el **número de discos** (entre 3 y 10) con el selector numérico.
- Hacer clic en **Reiniciar** para aplicar el número de discos elegido y comenzar una partida nueva.
- Mover un disco haciendo **clic en el poste de origen** y luego **clic en el poste de destino**.
- Hacer clic en **Resolver automáticamente** para ver la solución óptima animada, calculada mediante búsqueda en anchura (BFS) sobre el grafo de estados.

### 4. (Opcional) Importar el proyecto en un IDE

El proyecto no usa Maven ni Gradle, por lo que basta con abrir la carpeta como un proyecto Java "plano":

- **IntelliJ IDEA:** `File → Open...` → selecciona la carpeta del repositorio → cuando lo pida, marca la carpeta como *Sources Root* si no lo detecta automáticamente.
- **Eclipse:** `File → New → Java Project`, desmarca "Use default location" y apunta a la carpeta clonada, o usa `File → Import → Existing Projects into Workspace`.
- **VS Code:** instala el *Extension Pack for Java* y abre la carpeta con `code .`; el proyecto se detecta automáticamente.

En cualquiera de los tres, la clase con el método `main` a ejecutar es `TorresHanoiGrafo`.

### 5. (Opcional) Empaquetar como .jar ejecutable

```bash
javac *.java
jar cfe TorresHanoiGrafo.jar TorresHanoiGrafo *.class
java -jar TorresHanoiGrafo.jar
```

## Solución de problemas

| Problema | Causa probable | Solución |
|---|---|---|
| `javac: command not found` | No hay un JDK instalado (o solo hay un JRE) | Instala un JDK (ver sección de requisitos) y agrégalo al `PATH` |
| `Error: Could not find or load main class TorresHanoiGrafo` | Se ejecutó `java` desde una carpeta distinta a la de los `.class` | Ejecuta `java TorresHanoiGrafo` desde la misma carpeta donde compilaste |
| La ventana no aparece / error relacionado con `Headless` | El entorno no tiene servidor gráfico (por ejemplo, una VM o un contenedor sin X11) | Ejecuta el proyecto en un equipo con escritorio, o configura un servidor X / VNC |
| Referencia ambigua a `Timer` o `List` al compilar | Se editó el código y se perdieron los imports explícitos | Verifica que `VentanaHanoi.java` importe `javax.swing.Timer` y `java.util.List` explícitamente (ver comentarios en el propio archivo) |

## Informe del proyecto

El análisis y diseño orientado a objetos completo (requerimientos, diagramas UML, patrones de diseño, MVC, etc.) se encuentra en [`Informe_TorresHanoiGrafo.docx`](./Informe_TorresHanoiGrafo.docx), incluido en este mismo repositorio.

## Licencia

Proyecto académico de uso educativo.
