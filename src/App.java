import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

abstract class Object3D {
    protected final String shapeName;
    
    public Object3D(String shapeName) {
        this.shapeName = shapeName;
    }
    
    public String getShapeName() {
        return shapeName;
    }
    
    public abstract double getVolume();
    public abstract double getSurfaceArea();
}

enum ShapeType {
    SPHERE("SPHERE"),
    CYLINDER("CYLINDER"),
    CUBOID("CUBOID"),
    CUBE("CUBE");
    
    private final String name;
    
    ShapeType(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
}

class Sphere extends Object3D {
    private final double radius;
    
    public Sphere(double radius) {
        super("SPHERE");
        this.radius = radius;
    }
    
    public double getRadius() {
        return radius;
    }
    
    @Override
    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }
    
    @Override
    public double getSurfaceArea() {
        return 4 * Math.PI * radius * radius;
    }
}

class Cylinder extends Object3D {
    private final double radius;
    private final double height;
    
    public Cylinder(double radius, double height) {
        super("CYLINDER");
        this.radius = radius;
        this.height = height;
    }
    
    public double getRadius() {
        return radius;
    }
    
    public double getHeight() {
        return height;
    }
    
    @Override
    public double getVolume() {
        return Math.PI * radius * radius * height;
    }
    
    @Override
    public double getSurfaceArea() {
        return 2 * Math.PI * radius * (radius + height);
    }
}

class Cuboid extends Object3D {
    private final double width;
    private final double height;
    private final double length;
    
    public Cuboid(double width, double height, double length) {
        super("CUBOID");
        this.width = width;
        this.height = height;
        this.length = length;
    }
    
    public double getWidth() {
        return width;
    }
    
    public double getHeight() {
        return height;
    }
    
    public double getLength() {
        return length;
    }
    
    @Override
    public double getVolume() {
        return width * height * length;
    }
    
    @Override
    public double getSurfaceArea() {
        return 2 * (width * height + width * length + height * length);
    }
}

class Cube extends Object3D {
    private final double side;
    
    public Cube(double side) {
        super("CUBE");
        this.side = side;
    }
    
    public double getSide() {
        return side;
    }
    
    @Override
    public double getVolume() {
        return side * side * side;
    }
    
    @Override
    public double getSurfaceArea() {
        return 6 * side * side;
    }
}

class ShapeUtils {
    private static final Scanner scanner = new Scanner(System.in);
    
    public static Sphere createSphere() {
        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();
        return new Sphere(radius);
    }
    
    public static Cylinder createCylinder() {
        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();
        System.out.print("Enter height: ");
        double height = scanner.nextDouble();
        return new Cylinder(radius, height);
    }
    
    public static Cuboid createCuboid() {
        System.out.print("Enter width: ");
        double width = scanner.nextDouble();
        System.out.print("Enter height: ");
        double height = scanner.nextDouble();
        System.out.print("Enter length: ");
        double length = scanner.nextDouble();
        return new Cuboid(width, height, length);
    }
    
    public static Cube createCube() {
        System.out.print("Enter side: ");
        double side = scanner.nextDouble();
        return new Cube(side);
    }
    
    public static Sphere createSphere(double radius) {
        return new Sphere(radius);
    }
    
    public static Cylinder createCylinder(double radius, double height) {
        return new Cylinder(radius, height);
    }
    
    public static Cuboid createCuboid(double width, double height, double length) {
        return new Cuboid(width, height, length);
    }
    
    public static Cube createCube(double side) {
        return new Cube(side);
    }
    
    public static void printAllShapes(List<Object3D> shapes) {
        if (shapes.isEmpty()) {
            System.out.println("No shapes available.");
            return;
        }
        
        for (Object3D shape : shapes) {
            System.out.printf("Name: %s, Volume: %.0f, Surface Area: %.0f%n",
                shape.getShapeName(),
                (double) Math.round(shape.getVolume()),
                (double) Math.round(shape.getSurfaceArea()));
        }
    }
    
    public static void addShapeToList(List<Object3D> shapes, Object3D shape) {
        shapes.add(shape);
        System.out.println("Shape added successfully!");
    }
    
    public static void displayMainMenu() {
        System.out.println("\n=== 3D Shape Manager ===");
        System.out.println("1. tambah bentuk");
        System.out.println("2. print semua bentuk");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }
    
    public static void displayShapeMenu() {
        System.out.println("\n=== Add New 3D Object ===");
        System.out.println("1. Sphere");
        System.out.println("2. Cylinder");
        System.out.println("3. Cuboid");
        System.out.println("4. Cube");
        System.out.print("Choose shape type: ");
    }
}

public class App {

    public static void main(String[] args) {
        List<Object3D> shapes = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        do {
            ShapeUtils.displayMainMenu();
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    ShapeUtils.displayShapeMenu();
                    int shapeChoice = scanner.nextInt();
                    Object3D newShape = null;
                    
                    switch (shapeChoice) {
                        case 1:
                            newShape = ShapeUtils.createSphere();
                            break;
                        case 2:
                            newShape = ShapeUtils.createCylinder();
                            break;
                        case 3:
                            newShape = ShapeUtils.createCuboid();
                            break;
                        case 4:
                            newShape = ShapeUtils.createCube();
                            break;
                        default:
                            System.out.println("Invalid shape type.");
                    }
                    
                    if (newShape != null) {
                        ShapeUtils.addShapeToList(shapes, newShape);
                    }
                    break;
                case 2:
                    ShapeUtils.printAllShapes(shapes);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 0);
        
        scanner.close();
    }
}