package agh.po.symulator;

public enum EngineType
{
    PETROL("Fiat", "Benzynowy 1.6", 120, 6000, 6500),
    DIESEL("Volkswagen", "Diesel 2.0 TDI", 165, 9500, 4500),
    SPORT("Porsche", "GT3RSB6-24V", 190, 45000, 9000);

    private final String vendor;
    private final String model;
    private final double weight;
    private final double price;
    private final int maxRPM;

    EngineType(String vendor, String model, double weight, double price, int maxRPM)
    {
        this.vendor = vendor;
        this.model = model;
        this.weight = weight;
        this.price = price;
        this.maxRPM = maxRPM;
    }

    public Engine create()
    {
        return new Engine(maxRPM, vendor, model, price, weight);
    }

    @Override
    public String toString()
    {
        return vendor + " " + model + " (max " + maxRPM + " obr/min)";
    }
}
