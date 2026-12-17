package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddCarController
{
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private ComboBox<EngineType> engineComboBox;
    @FXML private ComboBox<Integer> gearsComboBox;
    @FXML private Button confirmButton;
    @FXML private Button cancelButton;

    private CarController mainController;

    @FXML
    public void initialize()
    {
        engineComboBox.getItems().addAll(EngineType.values());
        engineComboBox.getSelectionModel().selectFirst();

        gearsComboBox.getItems().addAll(5, 6, 8);
        gearsComboBox.getSelectionModel().selectFirst();
    }

    public void setMainController(CarController mainController)
    {
        this.mainController = mainController;
    }

    @FXML
    private void onConfirmButton()
    {
        String model = modelTextField.getText().trim();
        String registration = registrationTextField.getText().trim().toUpperCase();
        String weightText = weightTextField.getText().trim().replace(',', '.');

        if (model.isEmpty())
        {
            showError("Podaj model samochodu.");
            return;
        }
        if (registration.isEmpty())
        {
            showError("Podaj numer rejestracyjny.");
            return;
        }
        if (mainController.isRegistrationTaken(registration))
        {
            showError("Samochód o numerze " + registration + " już istnieje.");
            return;
        }

        double bodyWeight;
        try
        {
            bodyWeight = Double.parseDouble(weightText);
        }
        catch (NumberFormatException e)
        {
            showError("Waga musi być liczbą (np. 1100).");
            return;
        }
        if (bodyWeight <= 0 || bodyWeight > 10000)
        {
            showError("Waga musi być z zakresu (0, 10000] kg.");
            return;
        }

        int gears = gearsComboBox.getValue();
        Engine engine = engineComboBox.getValue().create();
        Clutch clutch = new Clutch("Bosch", "PoteznaDwumasa", 1200, 15);
        Transmission transmission = new Transmission(gears, clutch, "Bosch", "HK8" + gears + "RS", 4000 + 500 * gears, 50 + 3 * gears);
        Car newCar = new Car(model, registration, bodyWeight, engine, transmission, new Position(40, 40));

        mainController.addCar(newCar);
        close();
    }

    @FXML
    private void onCancelButton()
    {
        close();
    }

    private void close()
    {
        ((Stage) confirmButton.getScene().getWindow()).close();
    }

    private void showError(String message)
    {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setTitle("Błędne dane");
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
