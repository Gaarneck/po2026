package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class CarController implements CarListener
{
    private static final int RPM_STEP = 100;

    // --- Samochód ---
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField velocityTextField;
    @FXML private TextField carStateTextField;
    @FXML private TextField positionTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    // --- Skrzynia biegów ---
    @FXML private TextField gearboxModelTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearTextField;
    @FXML private Button shiftUpButton;
    @FXML private Button shiftDownButton;

    // --- Silnik ---
    @FXML private TextField engineModelTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField engineRpmTextField;
    @FXML private Button throttleUpButton;
    @FXML private Button throttleDownButton;

    // --- Sprzęgło ---
    @FXML private TextField clutchModelTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button clutchPressButton;
    @FXML private Button clutchReleaseButton;

    // --- Pasek i mapa ---
    @FXML private ComboBox<Car> carComboBox;
    @FXML private Button addNewCarButton;
    @FXML private Button deleteCarButton;
    @FXML private Pane mapPane;
    @FXML private VBox carBox;
    @FXML private ImageView carImageView;
    @FXML private Label carLabel;

    private final ObservableList<Car> cars = FXCollections.observableArrayList();
    private Car car;

    @FXML
    public void initialize()
    {
        cars.add(createCar("Porsche 911 GT3", "KR 911GT", 1200, EngineType.SPORT.create(), 8, 40, 40));
        cars.add(createCar("Fiat Tipo", "KR 12345", 1050, EngineType.PETROL.create(), 5, 40, 120));
        cars.add(createCar("Audi A4", "KR 67890", 1350, EngineType.DIESEL.create(), 6, 40, 200));

        carComboBox.setItems(cars);
        carComboBox.setOnAction(event -> setActiveCar(carComboBox.getSelectionModel().getSelectedItem()));

        mapPane.setOnMouseClicked(event -> {
            if (car == null)
            {
                return;
            }
            double maxX = Math.max(0, mapPane.getWidth() - carBox.getWidth());
            double maxY = Math.max(0, mapPane.getHeight() - carBox.getHeight());
            double x = clamp(event.getX() - carBox.getWidth() / 2, 0, maxX);
            double y = clamp(event.getY() - carBox.getHeight() / 2, 0, maxY);
            car.driveTo(new Position(x, y));
        });

        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(mapPane.widthProperty());
        clip.heightProperty().bind(mapPane.heightProperty());
        mapPane.setClip(clip);

        carComboBox.getSelectionModel().selectFirst();
        setActiveCar(carComboBox.getSelectionModel().getSelectedItem());
    }

    private Car createCar(String model, String registration, double bodyWeight,
                          Engine engine, int gears, double x, double y)
    {
        Clutch clutch = new Clutch("Bosch", "PoteznaDwumasa", 1200, 15);
        Transmission transmission = new Transmission(gears, clutch, "Bosch", "HK8" + gears + "RS", 4000 + 500 * gears, 50 + 3 * gears);
        return new Car(model, registration, bodyWeight, engine, transmission, new Position(x, y));
    }

    // ---------- Obserwator ----------

    @Override
    public void update()
    {
        Platform.runLater(this::refresh);
    }

    private void setActiveCar(Car newCar)
    {
        if (car == newCar)
        {
            return;
        }
        if (car != null)
        {
            car.removeListener(this);
        }
        car = newCar;
        if (car != null)
        {
            car.addListener(this);
        }
        refresh();
    }

    // ---------- Akcje ----------

    @FunctionalInterface
    private interface CarAction
    {
        void execute(Car c) throws Exception;
    }

    private void perform(CarAction action)
    {
        if (car == null)
        {
            showError("Brak wybranego samochodu.");
            return;
        }
        try
        {
            action.execute(car);
        }
        catch (Exception e)
        {
            showError(e.getMessage());
        }
    }

    @FXML
    private void onStartButton()
    {
        perform(Car::startEngine);
    }

    @FXML
    private void onStopButton()
    {
        perform(Car::stopEngine);
    }

    @FXML
    private void onThrottleUpButton()
    {
        perform(c -> c.increaseRPM(RPM_STEP));
    }

    @FXML
    private void onThrottleDownButton()
    {
        perform(c -> c.decreaseRPM(RPM_STEP));
    }

    @FXML
    private void onShiftUpButton()
    {
        perform(Car::shiftUp);
    }

    @FXML
    private void onShiftDownButton()
    {
        perform(Car::shiftDown);
    }

    @FXML
    private void onClutchPressButton()
    {
        perform(Car::pressClutch);
    }

    @FXML
    private void onClutchReleaseButton()
    {
        perform(Car::releaseClutch);
    }

    @FXML
    private void onAddNewCarButton()
    {
        try
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("add-car-view.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Dodaj nowy samochód");
            stage.initOwner(addNewCarButton.getScene().getWindow());
            stage.initModality(Modality.WINDOW_MODAL);

            AddCarController controller = loader.getController();
            controller.setMainController(this);
            stage.show();
        }
        catch (IOException e)
        {
            showError("Nie udało się otworzyć okna dodawania: " + e.getMessage());
        }
    }

    @FXML
    private void onDeleteCarButton()
    {
        Car selected = carComboBox.getSelectionModel().getSelectedItem();
        if (selected == null)
        {
            showError("Nie wybrano samochodu do usunięcia.");
            return;
        }
        selected.removeListener(this);
        selected.interrupt();
        cars.remove(selected);

        if (cars.isEmpty())
        {
            carComboBox.getSelectionModel().clearSelection();
            setActiveCar(null);
        }
        else
        {
            carComboBox.getSelectionModel().selectFirst();
            setActiveCar(carComboBox.getSelectionModel().getSelectedItem());
        }
    }

    // ---------- Wywoływane z okna dodawania ----------

    public void addCar(Car newCar)
    {
        cars.add(newCar);
        carComboBox.getSelectionModel().select(newCar);
        setActiveCar(newCar);
    }

    public boolean isRegistrationTaken(String registration)
    {
        for (Car c : cars)
        {
            if (c.getRegistration().equalsIgnoreCase(registration))
            {
                return true;
            }
        }
        return false;
    }

    // ---------- Widok ----------

    private void refresh()
    {
        if (car == null)
        {
            clearView();
            return;
        }

        modelTextField.setText(car.getModel());
        registrationTextField.setText(car.getRegistration());
        weightTextField.setText(String.format("%.0f kg", car.getWeight()));
        velocityTextField.setText(String.format("%.1f", car.getVelocity()));
        carStateTextField.setText(car.getIgnition() ? "Włączony" : "Wyłączony");
        positionTextField.setText(car.getPosition().toString());

        Transmission transmission = car.getTransmission();
        showComponent(transmission, gearboxModelTextField, gearboxPriceTextField, gearboxWeightTextField);
        gearTextField.setText((transmission.getGear() == 0 ? "N (luz)" : String.valueOf(transmission.getGear()))
                + " / " + transmission.getNumberOfGears());

        Engine engine = car.getEngine();
        showComponent(engine, engineModelTextField, enginePriceTextField, engineWeightTextField);
        engineRpmTextField.setText(engine.getRPM() + " / " + engine.getMaxRPM());

        Clutch clutch = transmission.getClutch();
        showComponent(clutch, clutchModelTextField, clutchPriceTextField, clutchWeightTextField);
        clutchStateTextField.setText(clutch.isPressed() ? "Wciśnięte" : "Zwolnione");

        carBox.setVisible(true);
        carLabel.setText(car.getRegistration());
        carBox.setTranslateX(car.getPosition().getX());
        carBox.setTranslateY(car.getPosition().getY());
    }

    private void showComponent(Component component, TextField nameField, TextField priceField, TextField weightField)
    {
        nameField.setText(component.getName());
        priceField.setText(String.format("%.2f zł", component.getPrice()));
        weightField.setText(String.format("%.1f kg", component.getWeight()));
    }

    private void clearView()
    {
        TextField[] fields = {
                modelTextField, registrationTextField, weightTextField, velocityTextField,
                carStateTextField, positionTextField,
                gearboxModelTextField, gearboxPriceTextField, gearboxWeightTextField, gearTextField,
                engineModelTextField, enginePriceTextField, engineWeightTextField, engineRpmTextField,
                clutchModelTextField, clutchPriceTextField, clutchWeightTextField, clutchStateTextField
        };
        for (TextField f : fields)
        {
            f.clear();
        }
        carBox.setVisible(false);
    }

    private void showError(String message)
    {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private static double clamp(double value, double min, double max)
    {
        return Math.max(min, Math.min(max, value));
    }
}
