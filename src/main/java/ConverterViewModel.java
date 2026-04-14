import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ConverterViewModel {

    private final ConverterService service;

    private final StringProperty errorMessage = new SimpleStringProperty();

    private final StringProperty fromText = new SimpleStringProperty("0");
    private final StringProperty toText = new SimpleStringProperty("0");

    private final ObservableList<MeasurementUnit> units = FXCollections.observableArrayList(
            MeasurementUnit.values()
    );
    private final ObjectProperty<MeasurementUnit> chosenFromUnit = new SimpleObjectProperty<>(
            MeasurementUnit.getDefault()
    );
    private final ObjectProperty<MeasurementUnit> chosenToUnit = new SimpleObjectProperty<>(
            MeasurementUnit.getDefault()
    );


    public ConverterViewModel(ConverterService service) {
        this.service = service;
    }

    public StringProperty fromTextProperty() {
        return fromText;
    }

    public StringProperty toTextProperty() {
        return toText;
    }

    public ObservableList<MeasurementUnit> unitsProperty() {
        return units;
    }

    public ObjectProperty<MeasurementUnit> chosenFromUnitProperty() {
        return chosenFromUnit;
    }

    public ObjectProperty<MeasurementUnit> chosenToUnitProperty() {
        return chosenToUnit;
    }

    public StringProperty errorMessageProperty() {
        return errorMessage;
    }

    public void onConvert() {
        double value;

        try {
            value = Double.parseDouble(fromText.get().replaceAll(",", "."));
        } catch (NumberFormatException e) {
            errorMessage.set("Use only numbers");
            return;
        }

        try {
            double result = service.convert(value, chosenFromUnit.get(), chosenToUnit.get());
            toText.set(Double.toString(result));
        } catch (IllegalArgumentException e) {
            errorMessage.set(e.getMessage());
        }
    }

    public void onSwitch() {
        swapPropertyValue(fromText, toText);
        swapPropertyValue(chosenFromUnit, chosenToUnit);
        onConvert();
    }

    private <T> void swapPropertyValue(Property<T> item1, Property<T> item2) {
        T temp = item1.getValue();
        item1.setValue(item2.getValue());
        item2.setValue(temp);
    }
}
