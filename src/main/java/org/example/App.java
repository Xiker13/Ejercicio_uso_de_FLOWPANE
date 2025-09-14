package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Clase principal de la aplicación JavaFX
 *
 * <p>
 * Se encarga de inicializar la interfaz de usuario cargando el archivo
 * FXML {@code FlowPaneView.fxml} y mostrando la ventana principal
 * </p>
 */
public class App extends Application {

    /**
     * Metodo de inicio de la aplicación JavaFX
     *
     * @param stage la escena principal donde se carga la interfaz
     * @throws Exception por si ocurre un error al cargar el archivo FXML
     */
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/FlowPaneView.fxml"));
        Scene scene = new Scene(loader.load(), 650, 130);
        stage.setScene(scene);
        stage.setTitle("FlowPane Alignment con FXML");

        stage.show();
    }


    /**
     * Metodo que lanza la aplicación
     *
     */
    public static void main(String[] args) {
        launch(args);
    }
}
