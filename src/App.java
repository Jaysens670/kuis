import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    private static final List<Object3D> shapes = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome to 3D Shape Manager!");
        
        while (true) {
            ShapeUtils.displayMainMenu();
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    addNewShape();
                    break;
                case 2:
                    ShapeUtils.printAllShapes(shapes);
                    break;
                case 0:
                    System.out.println("Thank you for using 3D Shape Manager!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private static void addNewShape() {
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
                System.out.println("Invalid shape type. Please try again.");
                return;
        }
        
        if (newShape != null) {
            ShapeUtils.addShapeToList(shapes, newShape);
        }
    }
}
