package agh.po.symulator;

public class Component
{
    String vendor;
    String model;
    double price;
    double weight;

    public Component(String vendor, String model, double price, double weight)
    {
        this.vendor = vendor;
        this.model = model;
        this.price = price;
        this.weight = weight;
    }

    public String getVendor()
    {
        return vendor;
    }

    public String getModel()
    {
        return model;
    }

    public double getPrice()
    {
        return price;
    }

    public double getWeight()
    {
        return weight;
    }

    public String getName()
    {
        return vendor + " " + model;
    }

    @Override
    public String toString()
    {
        return getName();
    }
}
