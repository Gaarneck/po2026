package agh.po.symulator;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Car extends Thread
{
    public static final double SPEED_FACTOR = 0.05;
    private static final double DT = 0.1;

    private final String model;
    private final String registration;
    private final double bodyWeight;

    Engine engine;
    Transmission transmission;
    Position position;
    private volatile Position target;

    private final List<CarListener> listeners = new CopyOnWriteArrayList<>();

    public Car(String model, String registration, double bodyWeight,
               Engine engine, Transmission transmission, Position position)
    {
        this.model = model;
        this.registration = registration;
        this.bodyWeight = bodyWeight;
        this.engine = engine;
        this.transmission = transmission;
        this.position = position;

        setName("Car-" + registration);
        setDaemon(true);
        start();
    }

    public void addListener(CarListener l)
    {
        listeners.add(l);
    }

    public void removeListener(CarListener l)
    {
        listeners.remove(l);
    }

    private void notifyListeners()
    {
        for (CarListener l : listeners)
        {
            l.update();
        }
    }

    public void startEngine()
    {
        if (!engine.engineState())
        {
            engine.start();
            notifyListeners();
        }
    }

    public void stopEngine()
    {
        engine.stop();
        transmission.setNeutral();
        notifyListeners();
    }

    public void increaseRPM(int increment) throws Exception
    {
        checkRunning();
        engine.increaseRPM(increment);
        notifyListeners();
    }

    public void decreaseRPM(int decrement) throws Exception
    {
        checkRunning();
        engine.decreaseRPM(decrement);
        notifyListeners();
    }

    public void shiftUp() throws Exception
    {
        transmission.shiftUp();
        notifyListeners();
    }

    public void shiftDown() throws Exception
    {
        transmission.shiftDown();
        notifyListeners();
    }

    public void pressClutch()
    {
        transmission.getClutch().press();
        notifyListeners();
    }

    public void releaseClutch()
    {
        transmission.getClutch().release();
        notifyListeners();
    }

    public void driveTo(Position newTarget)
    {
        this.target = newTarget;
        notifyListeners();
    }

    private void checkRunning() throws Exception
    {
        if (!engine.engineState())
        {
            throw new Exception("Silnik jest wyłączony - najpierw włącz samochód.");
        }
    }

    @Override
    public void run()
    {
        while (true)
        {
            Position current = target;
            if (current != null && !position.isEqual(current))
            {
                position.move(DT, getVelocity(), current);
                notifyListeners();
            }
            try
            {
                Thread.sleep(100);
            }
            catch (InterruptedException e)
            {
                return;
            }
        }
    }

    public double getVelocity()
    {
        if (!engine.engineState() || transmission.getClutch().isPressed())
        {
            return 0.0;
        }
        return SPEED_FACTOR * engine.getRPM() * transmission.getRatio();
    }

    public boolean getIgnition()
    {
        return engine.engineState();
    }

    public double getWeight()
    {
        return bodyWeight + engine.getWeight() + transmission.getWeight()
                + transmission.getClutch().getWeight();
    }

    public String getModel()
    {
        return model;
    }

    public String getRegistration()
    {
        return registration;
    }

    public Engine getEngine()
    {
        return this.engine;
    }

    public Transmission getTransmission()
    {
        return this.transmission;
    }

    public Position getPosition()
    {
        return position;
    }

    public Position getTarget()
    {
        return target;
    }

    @Override
    public String toString()
    {
        return model + " (" + registration + ")";
    }

    public static void main(String[] args) throws Exception
    {
        Position p = new Position(0, 0);
        Position goal = new Position(3, 4);
        while (!p.isEqual(goal))
        {
            p.move(0.1, 10, goal);
            System.out.println(p);
        }

        Clutch clutch = new Clutch("Bosch", "PoteznaDwumasa", 1200, 15);
        Transmission transmission = new Transmission(8, clutch, "Bosch", "HK812RS", 8000, 70);
        Engine engine = new Engine(12000, "Porsche", "GT3RSB6-24V", 45000, 190);
        Car car = new Car("Porsche 911", "KR 911GT", 1200, engine, transmission, new Position(0, 0));

        car.startEngine();
        car.pressClutch();
        car.shiftUp();
        car.releaseClutch();
        car.increaseRPM(1200);
        car.driveTo(new Position(300, 200));

        for (int i = 0; i < 20; i++)
        {
            Thread.sleep(100);
            System.out.printf("v = %.1f, pozycja = %s%n", car.getVelocity(), car.getPosition());
        }
    }
}
