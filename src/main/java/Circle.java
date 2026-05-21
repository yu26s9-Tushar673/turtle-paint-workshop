import java.awt.*;

public class Circle extends Shape{
    private int radius;

    public Circle(World world, Point location, Color color, int border, int radius) {
        super(world, location, color, border);
        this.radius = radius;
    }

    @Override
    public void paint() {

    }
    public int getRadius() {
        return radius; }
    public void setRadius(int radius) { this.radius = radius; }
}
