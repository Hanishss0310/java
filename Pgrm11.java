
interface Shape {
double area();
double perimeter();
}
class Circle implements Shape {
private double radius;
public Circle(double radius) {
this.radius = radius;
}
public double area() {
return Math.PI * radius * radius;
}
public double perimeter() {
return 2 * Math.PI * radius;
}
}

class Rectangle implements Shape {
private double length;
private double breadth;
public Rectangle(double length, double breadth) {
this.length = length;
this.breadth = breadth;
}
public double area() {
return length * breadth;
}
public double perimeter() {
return 2 * (length + breadth);
}
}
public class Sample {
public static void main(String[] args) {
Circle circle = new Circle(5.0); // radius = 5
System.out.println("Circle:");
System.out.println("Area = " + circle.area());
System.out.println("Perimeter = " + circle.perimeter());
Rectangle rectangle = new Rectangle(4.0, 6.0); // length = 4, breadth = 6
System.out.println("\nRectangle:");
System.out.println("Area = " + rectangle.area());
System.out.println("Perimeter = " + rectangle.perimeter());
}
}