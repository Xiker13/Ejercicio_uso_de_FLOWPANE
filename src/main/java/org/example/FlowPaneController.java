package org.example;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.scene.text.Text;

/**
 * Controlador de la vista {@code FlowPaneView.fxml}.
 *
 * <p>Se encarga de inicializar y configurar los tres {@link FlowPane}
 * de la interfaz, asignándoles una alineación y componentes hijos.</p>
 */
public class FlowPaneController {

    /** FlowPane alineado a {@code Pos.BOTTOM_RIGHT}. */
    @FXML
    private FlowPane fp1;

    /** FlowPane alineado a {@code Pos.BOTTOM_LEFT}. */
    @FXML
    private FlowPane fp2;

    /** FlowPane alineado a {@code Pos.CENTER}. */
    @FXML
    private FlowPane fp3;

    /**
     * Método de inicialización automática que se ejecuta tras cargar el FXML.
     *
     * <p>Configura cada {@link FlowPane} con su alineación correspondiente
     * y añade los nodos hijos (texto descriptivo y botones).</p>
     */
    @FXML
    private void initialize() {
        configurarFlowPane(fp1, Pos.BOTTOM_RIGHT);
        configurarFlowPane(fp2, Pos.BOTTOM_LEFT);
        configurarFlowPane(fp3, Pos.CENTER);
    }

    /**
     * Configura un {@link FlowPane} con una alineación específica y agrega
     * un {@link Text} y tres {@link Button}.
     *
     * @param fp el {@code FlowPane} a configurar
     * @param alignment la alineación de los elementos dentro del panel
     */
    private void configurarFlowPane(FlowPane fp, Pos alignment) {
        fp.setAlignment(alignment);
        fp.getChildren().addAll(
                new Text(alignment.toString()),
                new Button("Button 1"),
                new Button("Button 2"),
                new Button("Button 3")
        );
    }
}
