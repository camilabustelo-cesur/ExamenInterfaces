# Clínica Huellas

Aplicación de escritorio en JavaFX para gestionar las mascotas de una clínica veterinaria y su historial de visitas.

Los datos se guardan **solo en memoria**: al abrir la aplicación se cargan 7 mascotas y 8 visitas de ejemplo, y al cerrarla se pierden los cambios.

## Funciones

| Historia | Función | Pantalla |
|---|---|---|
| H1 | Listado de mascotas con nombre, especie y dueño | Principal |
| H2 | Búsqueda por nombre mientras se escribe, combinable con el filtro por especie | Principal |
| H3 | Baja de una mascota, con confirmación | Principal |
| H5 | Alta de una mascota | Nueva mascota |
| H6 | Ficha de la mascota con su historial de visitas | Detalles de mascota |
| H7 | Registro de una visita con fecha, motivo e importe | Nueva visita |
| H8 | Totales de mascotas, por especie, y total facturado | Principal y detalles |

### Reglas de los datos

- **Mascota:** nombre, especie y dueño son obligatorios. La fecha de nacimiento y el teléfono son opcionales, y el teléfono solo admite números.
- **Visita:** fecha, motivo e importe son obligatorios. El importe admite hasta dos decimales, con coma o con punto.
- Una mascota puede tener muchas visitas y cada visita pertenece a una única mascota. Al eliminar una mascota se eliminan también sus visitas.
- Los totales de la pantalla principal cuentan todo lo que hay en memoria: no cambian al buscar o filtrar.

## Tecnologías

- Java 21
- JavaFX 21.0.6 (controles y FXML)
- Lombok 1.18.48
- Maven, con wrapper incluido

## Cómo ejecutarla

### IntelliJ IDEA

1. Abre la carpeta del proyecto y espera a que IntelliJ cargue las dependencias de Maven.
2. Usa un JDK 21 en *File > Project Structure*.
3. Si IntelliJ lo pide, activa el procesamiento de anotaciones, necesario para Lombok.
4. Ejecuta la clase `Launcher`.

### Terminal

Por ahora el proyecto **no compila con Maven desde la terminal** (`mvnw compile`, `mvnw javafx:run`). El `pom.xml` no declara Lombok como procesador de anotaciones, así que no se generan los constructores, getters y setters de los modelos.

## Estructura

```
src/main/
├── java/cbustelo/huellas/exameninterfaces/
│   ├── HelloApplication.java    Arranque, creación de los DAO y datos de ejemplo
│   ├── Launcher.java            Punto de entrada
│   ├── common/
│   │   ├── SceneNavigator.java  Cambio de pantalla e inyección de los DAO
│   │   └── AppContext.java      Datos compartidos entre pantallas
│   ├── controllers/             Un controlador por pantalla
│   ├── data/                    Interfaz DAO, MascotaDAO y VisitaDAO
│   └── models/                  Mascota, Visita y Especie
└── resources/
    ├── clinica_huellas.jpeg     Logo
    └── cbustelo/huellas/exameninterfaces/
        ├── styles/styles.css    Hoja de estilos común
        └── views/               Una vista FXML por pantalla
```

| Vista | Controlador |
|---|---|
| `main_view.fxml` | `MainController` |
| `register_view.fxml` | `RegisterController` |
| `details_view.fxml` | `DetailsController` |
| `visit_view.fxml` | `VisitController` |

## Manual de estilo

| Elemento | Valor |
|---|---|
| Fondo | Blanco |
| Verde `#2e7d6b` | Cabeceras y botones principales |
| Naranja `#f28c28` | Acciones destacadas y elementos seleccionados |
| Textos | Grises, con buen contraste sobre el fondo |
| Títulos | 22pt en negrita |
| Subtítulos | 16pt |
| Texto | 14pt |
| Logo | Máximo 64 px de alto |

Todo está definido en `styles.css`, que cargan las cuatro vistas.

## Autoría

Camila Bustelo Canobra
