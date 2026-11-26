package agh.po.symulator;
import agh.po.symulator.Component;

public class Clutch extends Component
{
    public boolean isEngaged;
    boolean clutchState()
    {
        return isEngaged;
    }
    public Clutch(String vendor, String model)
    {
        this.vendor = vendor;
        this.model = model;
    }
}
