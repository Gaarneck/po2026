package agh.po.symulator;

public class Position
{
    double x;
    double y;
    public Position(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public void move(int dt, int v, Position target)
    {
        double xToTarget = target.x - this.x;
        double yToTarget = target.y - this.y;
        double s = Math.sqrt(xToTarget * xToTarget + yToTarget * yToTarget);
        double moveX = v * dt * xToTarget / s;
        double moveY = v * dt * yToTarget / s;
        this.x += moveX;
        this.y += moveY;
        if (s < v * dt)
        {
            this.x = target.x;
            this.y = target.y;
        }
    }
}
