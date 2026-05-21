import java.awt.*;

public class MainApp
{
    public static void main(String[] args)
    {
        World world = new World(600, 600);

        Square square     = new Square(world, new Point(-100, -100), Color.RED, 3, 150);
        Circle circle     = new Circle(world, new Point(100, 100), Color.BLUE, 3, 75);
        Triangle triangle = new Triangle(world, new Point(-100, 100), Color.GREEN, 3, 150);
        Hexagon hexagon   = new Hexagon(world, new Point(100, -100), Color.ORANGE, 3, 75);

        square.paint();
        circle.paint();
        triangle.paint();
        hexagon.paint();
    }
}
