package agh.po.symulator;

public class Position
{
    public static final double EPSILON = 1e-6;

    private volatile double x;
    private volatile double y;

    public Position(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    public void update(double deltaX, double deltaY)
    {
        this.x += deltaX;
        this.y += deltaY;
    }

    public double distanceTo(Position other)
    {
        double dx = other.x - this.x;
        double dy = other.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public void move(double dt, double v, Position target)
    {
        if (target == null || v <= 0 || dt <= 0)
        {
            return;
        }
        double xToTarget = target.x - this.x;
        double yToTarget = target.y - this.y;
        double s = Math.sqrt(xToTarget * xToTarget + yToTarget * yToTarget);
        double step = v * dt;

        if (step >= s)
        {
            this.x = target.x;
            this.y = target.y;
            return;
        }
        this.x += step * xToTarget / s;
        this.y += step * yToTarget / s;
    }

    public boolean isEqual(Position other)
    {
        return other != null
                && Math.abs(this.x - other.x) < EPSILON
                && Math.abs(this.y - other.y) < EPSILON;
    }

    public String getPosition()
    {
        return toString();
    }

    @Override
    public String toString()
    {
        return String.format("(%.2f, %.2f)", x, y);
    }
}
