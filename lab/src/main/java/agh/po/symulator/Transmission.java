package agh.po.symulator;

public class Transmission extends Component
{
    int gear;            // 0 = luz
    int numberOfGears;
    Clutch clutch;

    public Transmission(int numberOfGears, Clutch clutch, String vendor, String model, double price, double weight)
    {
        super(vendor, model, price, weight);
        if (numberOfGears < 1)
        {
            throw new IllegalArgumentException("Skrzynia musi mieć co najmniej 1 bieg");
        }
        this.numberOfGears = numberOfGears;
        this.clutch = clutch;
    }

    public void shiftUp() throws Exception
    {
        checkClutch();
        if (gear < numberOfGears)
        {
            gear++;
        }
    }

    public void shiftDown() throws Exception
    {
        checkClutch();
        if (gear > 0)
        {
            gear--;
        }
    }

    private void checkClutch() throws Exception
    {
        if (!clutch.isPressed())
        {
            throw new Exception("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
    }

    public void setNeutral()
    {
        gear = 0;
    }

    public double getRatio()
    {
        return gear == 0 ? 0.0 : 0.1 + 0.25 * gear;
    }

    public int getGear()
    {
        return gear;
    }

    public int getNumberOfGears()
    {
        return numberOfGears;
    }

    public Clutch getClutch()
    {
        return this.clutch;
    }
}
