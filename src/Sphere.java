public class Sphere extends Object3D {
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
