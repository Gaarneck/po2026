package agh.po.symulator;
import agh.po.symulator.Component;

public class Clutch extends Component
{
    boolean isEngaged = false;
    public boolean clutchState()
    {
        return isEngaged;
    }
    public void engage()
    {
        isEngaged = true;
    }

    public void disengage()
    {
        isEngaged = false;
    }

    public Clutch(String vendor, String model)
    {
        this.vendor = vendor;
        this.model = model;
    }
}
