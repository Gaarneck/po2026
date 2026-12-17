package agh.po.symulator;

public class Clutch extends Component
{
    boolean isPressed = false;

    public Clutch(String vendor, String model, double price, double weight)
    {
        super(vendor, model, price, weight);
    }

    public boolean isPressed()
    {
        return isPressed;
    }

    public void press()
    {
        isPressed = true;
    }

    public void release()
    {
        isPressed = false;
    }
}
