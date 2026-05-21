import java.awt.*;

public abstract class Shape {
    protected Turtle turtle;
    protected Point location;
    protected Color color;
    protected int border;

    public Shape(World world, Point location, Color color, int border) {
        this.location = location;
        this.color = color;
        this.border = border;
        this.turtle = new Turtle(world, location.x, location.y);
        this.turtle.setColor(color);
        this.turtle.setPenWidth(border);
    }

    public abstract void paint();

    public Point getLocation() { return location; }
    public void setLocation(Point location) { this.location = location; }

    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }

    public int getBorder() { return border; }
    public void setBorder(int border) { this.border = border; }
}
