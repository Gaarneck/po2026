package agh.po.symulator;

public class Engine extends Component
{
    public static final int IDLE_RPM = 800;

    int RPM;
    int maxRPM;
    boolean isRunning;

    public Engine(int maxRPM, String vendor, String model, double price, double weight)
    {
        super(vendor, model, price, weight);
        if (maxRPM <= IDLE_RPM)
        {
            throw new IllegalArgumentException("Maksymalne obroty muszą być większe niż obroty jałowe (" + IDLE_RPM + ")");
        }
        this.maxRPM = maxRPM;
    }

    public void start()
    {
        isRunning = true;
        RPM = IDLE_RPM;
    }

    public void stop()
    {
        isRunning = false;
        RPM = 0;
    }

    public boolean engineState()
    {
        return isRunning;
    }

    public void increaseRPM(int increment)
    {
        if (!isRunning)
        {
            return;
        }
        RPM = Math.min(RPM + increment, maxRPM);
    }

    public void decreaseRPM(int decrement)
    {
        if (!isRunning)
        {
            return;
        }
        RPM = Math.max(RPM - decrement, IDLE_RPM);
    }

    public int getRPM()
    {
        return RPM;
    }

    public int getMaxRPM()
    {
        return maxRPM;
    }
}
