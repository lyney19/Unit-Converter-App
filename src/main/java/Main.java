import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        var viewModel = new ConverterViewModel(new ConverterService());

        var loader = new FXMLLoader(getClass().getResource("ConverterView.fxml"));
        loader.setControllerFactory(type -> new ConverterController(viewModel));

        var scene = new Scene(loader.load(), 600, 400);
        scene.getStylesheets().add(getClass().getResource("theme.css").toExternalForm());

        stage.setScene(scene);
        stage.getIcons().add(
                new Image(Objects.requireNonNull(getClass().getResourceAsStream("/icon.png")))
        );
        stage.setTitle("Unit converter");
        stage.show();
    }
}
