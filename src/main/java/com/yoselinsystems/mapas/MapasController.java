package com.yoselinsystems.mapas;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.*;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class MapasController {
    @FXML
    private Button btnMostrar;

    @FXML
    void onDraw(ActionEvent event) {
        // Cargar la imagen original
        Image originalImage = new Image("file:\\Users\\yosel\\Downloads\\Bts Characters Bt21.jpg");

        // Procesar la imagen a escala de grises
        Image grayImage = convertirAGris(originalImage);

        // Mostrar ambas imágenes en la interfaz
        ImageView originalView = new ImageView(originalImage);
        ImageView grayView = new ImageView(grayImage);

        HBox root = new HBox(10, originalView, grayView);
        Scene scene = new Scene(root, originalImage.getWidth() * 2 + 20, originalImage.getHeight());

        Stage primaryStage = new Stage();
        primaryStage.setTitle("Procesamiento de Mapa de Bits en JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();

    }

    private Image convertirAGris(Image image) {
        int width = (int) image.getWidth();
        int height = (int) image.getHeight();

        WritableImage gris = new WritableImage(width, height);
        PixelReader reader = image.getPixelReader();
        PixelWriter writer = gris.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color color = reader.getColor(x, y);


                double grisNivel = (color.getRed() + color.getGreen() + color.getBlue()) / 3.0;

                Color grisColor = new Color(grisNivel, grisNivel, grisNivel, color.getOpacity());

                writer.setColor(x, y, grisColor);
            }
        }

        return gris;

}
}
