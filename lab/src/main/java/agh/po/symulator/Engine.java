package agh.po.symulator;
import agh.po.symulator.Component;

public class Engine extends Component
{
    int RPM;
    int maxRPM;
    boolean isRunning;

    public Engine(int maxRPM, String vendor, String model)
    {
        this.maxRPM = maxRPM;
        this.vendor = vendor;
        this.model = model;
    }

    boolean engineState()
    {
        return isRunning;
    }

    public void increaseRPM(int increment)
    {
        if (this.RPM + increment >= this.maxRPM)
        {
            this.RPM = this.maxRPM;
            throw new IllegalArgumentException("Engine damage danger: High RPM!");
        }
        else
        {
            this.RPM += increment;
        }
    }

    public void decreaseRPM(int decrement)
    {
        if (this.RPM - decrement < 1000)
        {
            this.RPM = 0;
            throw new IllegalArgumentException("Engined died: Low RPM!");
        }
        else
        {
            this.RPM -= decrement;
        }
    }
}
