package agh.po.symulator;
import agh.po.symulator.Component;
import agh.po.symulator.Clutch;

public class Transmission extends Component
{
    int gear;
    int numberOfGears;
    Clutch clutch;

    public Transmission(int numberOfGears, Clutch clutch, String vendor, String model)
    {
        this.numberOfGears = numberOfGears;
        this.clutch = clutch;
        this.vendor = vendor;
        this.model = model;
    }

    void shiftUp()
    {
        if (!clutch.isEngaged)
        {
            throw new IllegalArgumentException("Engine died! Call mechanic. Your transmission doesn't exist anymore.");
        }
        this.gear++;
    }

    void shiftDown()
    {
        if (!clutch.isEngaged)
        {
            throw new IllegalArgumentException("Engine died! Call mechanic. Your transmission doesn't exist anymore.");
        }
        this.gear--;
    }
}
