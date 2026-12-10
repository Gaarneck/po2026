package agh.po.symulator;
import agh.po.symulator.*;

public class Car
{
    Engine engine;
    Transmission transmission;
    Position position;

    public Car(Engine engine, Transmission transmission, Position position)
    {
        this.engine = engine;
        this.transmission = transmission;
        this.position = position;
    }

    public Transmission getTransmission()
    {
        return this.transmission;
    }

    boolean ignition = false;

    public boolean getIgnition()
    {
        return ignition;
    }

    public void startEngine()
    {
        ignition = true;
    }

    public void stopEngine()
    {
        ignition = false;
    }

    public Engine getEngine()
    {
        return this.engine;
    }

    public static void main(String[] args)
    {
        Engine engine = new Engine(12000, "Porsche", "GT3RSB6-24V" );
        Clutch clutch = new Clutch("Bosch", "PoteznaDwumasa");
        Transmission transmission = new Transmission(8, clutch, "Bosch", "HK812RS");
        Position position = new Position(1, 1);
        Car car = new Car(engine, transmission, position);
        Position target = new Position(5, 5);
        while (position.x != target.x && position.y != target.y)
        {
            position.move(1, 5, target);
            System.out.println(position.x + ", " + position.y);
        }

    }
}
