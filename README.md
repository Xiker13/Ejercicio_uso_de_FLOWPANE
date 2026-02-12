# Ejercicio de uso de FlowPane

Este proyecto es una aplicación sencilla en **JavaFX** diseñada para demostrar el comportamiento del contenedor `FlowPane` y sus diferentes opciones de alineación.

## Descripción

La aplicación levanta una ventana que contiene tres secciones, cada una implementada con un `FlowPane` configurado con una alineación distinta:

1.  **BOTTOM_RIGHT** (Abajo a la derecha)
2.  **BOTTOM_LEFT** (Abajo a la izquierda)
3.  **CENTER** (Centrado)

Cada panel muestra un texto descriptivo de su alineación junto con tres botones de ejemplo, permitiendo visualizar cómo se distribuyen los elementos en el layout.

## Requisitos

*   Java JDK (versión 11 o superior recomendada)
*   Maven

## Cómo ejecutar

Para compilar y lanzar la aplicación, ejecuta el siguiente comando en la raíz del proyecto:

```bash
mvn clean javafx:run
```

## Estructura del proyecto

```
src
 └── main
     ├── java
     │    └── org
     │         └── example
     │              ├── App.java
     │              └── FlowPaneController.java
     └── resources
          └── org
               └── example
                    ├── FlowPaneView.fxml
                    └── estilos.css
```
