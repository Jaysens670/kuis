import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class ShapeUtils {
    private static final Scanner scanner = new Scanner(System.in);
    
    // Static utility methods for creating shapes with method overloading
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
    
    // Method overloading for creating shapes with parameters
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
    
    // Utility method to print all shapes
    public static void printAllShapes(List<Object3D> shapes) {
        if (shapes.isEmpty()) {
            System.out.println("No shapes available.");
            return;
        }
        
        for (Object3D shape : shapes) {
            System.out.printf("Name: %s, Volume: %.0f, Surface Area: %.0f%n",
                shape.getShapeName(),
                Math.round(shape.getVolume()),
                Math.round(shape.getSurfaceArea()));
        }
    }
    
    // Utility method to add shape to list
    public static void addShapeToList(List<Object3D> shapes, Object3D shape) {
        shapes.add(shape);
        System.out.println("Shape added successfully!");
    }
    
    // Utility method to display menu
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
