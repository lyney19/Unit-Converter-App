import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class ConverterController {

    private final ConverterViewModel viewModel;

    @FXML private TextField fromField;
    @FXML private ComboBox<MeasurementUnit> fromMeasurementUnit;

    @FXML private TextField toField;
    @FXML private ComboBox<MeasurementUnit> toMeasurementUnit;


    public ConverterController(ConverterViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @FXML
    private void initialize() {
        fromField.textProperty().bindBidirectional(viewModel.fromTextProperty());
        toField.textProperty().bindBidirectional(viewModel.toTextProperty());

        fromMeasurementUnit.setItems(viewModel.unitsProperty());
        fromMeasurementUnit.valueProperty().bindBidirectional(viewModel.chosenFromUnitProperty());

        toMeasurementUnit.setItems(viewModel.unitsProperty());
        toMeasurementUnit.valueProperty().bindBidirectional(viewModel.chosenToUnitProperty());

        viewModel.errorMessageProperty().addListener(
                (prop, oldMessage, newMessage) -> {
                    if (newMessage != null && !newMessage.isBlank()) {
                        notifyUser(newMessage);
                    }
                }
        );
    }

    @FXML
    private void onConvert(ActionEvent actionEvent) {
        viewModel.onConvert();
    }

    @FXML
    private void onSwitch(ActionEvent actionEvent) {
        viewModel.onSwitch();
    }

    private void notifyUser(String message) {
        var alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Operation failed...");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
