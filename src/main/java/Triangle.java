import java.awt.*;

public class Triangle extends Shape {
    private int base;

    public Triangle(World world, Point location, Color color, int border, int base) {
        super(world, location, color, border);
        this.base = base;
    }

    @Override
    public void paint() {

    }

    public int getSide() { return base; }
    public void setSide(int base) { this.base = base; }
}
