# AGENTS.md

Guía para agentes de código que trabajen en este proyecto. La descripción funcional está en `README.md`.

## Contexto

Examen de interfaces: aplicación JavaFX modular para una clínica veterinaria. Los datos viven **solo en memoria**; no añadas base de datos ni ficheros salvo que se pida.

`pom.xml` y `module-info.java` incluyen MySQL, `java.sql`, `java.naming` y JUnit, pero ningún código los usa.

Paquete base: `cbustelo.huellas.exameninterfaces`.

## Compilar y ejecutar

- JDK 21.
- Desde IntelliJ: ejecutar `Launcher`.
- **`mvnw compile` falla** con errores de constructores y métodos que no existen en `Mascota` y `Visita`. No es un error del código: falta `annotationProcessorPaths` con Lombok en `maven-compiler-plugin`. Además, el intento fallido borra clases de `target/classes`.
- No hay tests. Comprueba los cambios arrancando la aplicación y recorriendo las pantallas afectadas.
- El aviso `Loading FXML document with JavaFX API of version 26` es inofensivo: lo provoca la versión de SceneBuilder.

## Arquitectura

### Navegación

Todo cambio de pantalla pasa por `SceneNavigator.navigateToInjection(fxml, titulo)`, que crea un controlador **nuevo** cada vez y le pasa los DAO por constructor. No guardes en un controlador nada que deba sobrevivir a un cambio de pantalla.

Para añadir una pantalla:

1. Crea la vista en `resources/.../views/` y su controlador en `controllers/`.
2. Añade su `case` en `navigateToInjection`. Sin él se lanza `IllegalArgumentException`.
3. Declara el controlador en `fx:controller`.

La mascota seleccionada se pasa con `AppContext.getInstance().put("mascota", ...)`. `DetailsController` y `VisitController` la leen en `initialize()`, así que tiene que estar puesta antes de navegar.

### Datos

- `HelloApplication` crea el único `MascotaDAO` y el único `VisitaDAO`. No crees otros: tendrían datos distintos.
- `cargarDatosEjemplo()` se llama desde `init()`. No lo muevas a un controlador: duplicaría los datos en cada navegación.
- `VisitaDAO` no tiene lista propia: trabaja sobre `mascota.getVisitas()`.
- Guarda las visitas con `visitaDAO.save(...)`, nunca con `getVisitas().add(...)`. `save` asigna el `id` y enlaza la mascota.
- Los `id` los asigna `save`: crea los objetos nuevos con `id` a `null`.
- `save` y `update` de `VisitaDAO`, y `update` de `MascotaDAO`, lanzan `IllegalArgumentException` si el elemento o su mascota no existen.

### Modelos

- `Visita.mascota` debe conservar `@ToString.Exclude` y `@EqualsAndHashCode.Exclude`. Sin el segundo, `hashCode()` entra en bucle con `Mascota` y lanza `StackOverflowError`.
- `Mascota.getUltimaVisita()` se calcula a partir de las visitas; no es un campo.
- Los importes son `BigDecimal` y se crean a partir de texto. Las fechas son `LocalDate`.

### Pantalla principal

Después de cambiar datos sin salir de `MainController`, llama a `actualizarTabla()`, que respeta los filtros, y a `actualizarTotales()`, que cuenta siempre todo lo que hay en memoria.

## Convenciones de código

- Nombres, textos y mensajes en español.
- Sin comentarios en el código Java.
- Lombok limitado a lo visto en clase: `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor` y los `Exclude` indicados. No uses `@Builder` ni `@EqualsAndHashCode(onlyExplicitlyIncluded = true)`.
- Columnas de tabla con lambdas, `setCellValueFactory((row) -> ...)`, no con `PropertyValueFactory`.
- Campos con formato restringido mediante `TextFormatter`, como en `RegisterController` y `VisitController`.
- Fechas en pantalla como `dd/MM/yyyy` e importes con `String.format(Locale.of("es", "ES"), "%,.2f €", importe)`.
- Prioriza soluciones sencillas, al nivel de lo visto en clase.

## Vistas y estilos

- Usa las clases de `styles/styles.css`, no estilos en línea: `header`, `title`, `subtitle`, `text-secondary`, `toolbar-box`, `actions`, `button-accent` y `button-secondary`. Los botones sin clase son verdes.
- No añadas colores fuera del manual de estilo del `README.md`.
- Sobre el naranja, el texto va en gris oscuro: el blanco no tiene contraste suficiente.
- El alto del logo se controla con `fitHeight` en el FXML, con un máximo de 64.
- Cada vista carga `styles.css` con el atributo `stylesheets` del nodo raíz.
- Los `Alert` no heredan esos estilos: añádelos a su `DialogPane`, como hace `crearAlerta` en `MainController`.
- Todas las pantallas llevan la cabecera con el logo y, abajo a la izquierda, la etiqueta "Camila Bustelo Canobra" a 14pt.
- Las vistas se editan también con SceneBuilder: conserva los `fx:id` y los `onAction`.

## Git

Los commits van en español y empiezan por la historia de usuario cuando la hay, por ejemplo `H7 Registrar visita.`. No hagas commit ni push sin que se pida.
