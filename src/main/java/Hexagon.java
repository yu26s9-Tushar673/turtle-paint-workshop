import java.awt.*;

public class Hexagon extends Shape{
    private int side;

    public Hexagon(World world, Point location, Color color, int border, int side) {
        super(world, location, color, border);
        this.side = side;
    }

    @Override
    public void paint() {

    }

    public int getSide() { return side; }
    public void setSide(int side) { this.side = side; }
}
