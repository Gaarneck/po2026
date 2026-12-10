package agh.po.symulatorgui;

import javafx.fxml.FXML;
import agh.po.symulator.*;
import agh.po.symulatorgui.*;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class CarController
{
    public TextField registrationTextField;
    public TextField modelTextField;
    public Button startButton;
    public ComboBox<Car> carComboBox;
    public ImageView carImageView;
    public TextField weightTextField;
    public TextField velocityTextField;
    public Button stopButton;
    public TextField gearboxModelTextField;
    public TextField gearboxPriceTextField;
    public TextField gearboxWeightTextField;
    public TextField gearTextField;
    public Button shiftUpButton;
    public Button shiftDownButton;
    public TextField engineModelTextField;
    public TextField enginePriceTextField;
    public TextField engineWeightTextField;
    public TextField engineRpmTextField;
    public Button throttleUpButton;
    public Button throttleDownButton;
    public TextField clutchModelTextField;
    public TextField clutchPriceTextField;
    public TextField clutchWeightTextField;
    public TextField clutchStateTextField;
    public Button clutchEngageButton;
    public Button clutchDisengageButton;
    public Button addNewCarButton;
    public Button deleteCarButton;
    public VBox carBox;

    Engine engine = new Engine(12000, "Porsche", "GT3RSB6-24V" );
    Clutch clutch = new Clutch("Bosch", "PoteznaDwumasa");
    Transmission transmission = new Transmission(8, clutch, "Bosch", "HK812RS");
    Position position = new Position(1, 1);
    Car car = new Car(engine, transmission, position);
    Position target = new Position(5, 5);

    @FXML
    private void onStartButton()
    {
        car.startEngine();
    }
    @FXML
    private void onStopButton() {
        car.stopEngine();
        refreshView();
    }

    @FXML
    private void onThrottleUpButton() {
        car.getEngine().increaseRPM(100);
        refreshView();
    }

    @FXML
    private void onThrottleDownButton() {
        car.getEngine().decreaseRPM(100);
        refreshView();
    }

    @FXML
    private void onShiftUpButton() {
        car.getTransmission().shiftUp();
        refreshView();
    }

    @FXML
    private void onShiftDownButton() {
        car.getTransmission().shiftDown();
        refreshView();
    }

    @FXML
    private void onClutchEngageButton() {
        car.getTransmission().getClutch().engage();
        refreshView();
    }

    @FXML
    private void onClutchDisengageButton() {
        car.getTransmission().getClutch().disengage();
        refreshView();
    }

//    @FXML
//    private void onAddNewCarButton() {
//        String registration = registrationTextField.getText();
//        String model = modelTextField.getText();
//
//        Engine newEngine = new Engine(12000, "Porsche", model.isBlank() ? "GT3RSB6-24V" : model);
//        Clutch newClutch = new Clutch("Bosch", "PoteznaDwumasa");
//        Transmission newTransmission = new Transmission(8, newClutch, "Bosch", "HK812RS");
//        Car newCar = new Car(newEngine, newTransmission, new Position(1, 1));
//        cars.add(newCar);
//        carComboBox.getSelectionModel().select(newCar);
//        car = newCar;
//        refreshView();
//    }

//    @FXML
//    private void onDeleteCarButton() {
//        Car selected = carComboBox.getSelectionModel().getSelectedItem();
//        if (selected != null && cars.size() > 1) {
//            cars.remove(selected);
//            car = carComboBox.getSelectionModel().getSelectedItem();
//            refreshView();
//        }
//    }

    private void refreshView() {
        if (car == null) {
            return;
        }
    }
}
