
abstract class GeometricClass 
{
    public abstract double area();
    public abstract double perimeter();
}

class Triangle extends GeometricClass {
    private double side1;
    private double side2;
    private double side3;

    public Triangle(double side1, double side2, double side3) 
    {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
      area()
    {
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
    public double perimeter() 
    {
        return side1 + side2 + side3;
    }
    class Square extends GeometricClass
    {
        private double side;
    }
    public Square(double side)
    {
        this.side = side;
    }
    public double area()
    {
        return 4 * side;
    }
    public double perimeter()
    {
        return side * side;
    }


}
