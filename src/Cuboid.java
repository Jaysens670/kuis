public class Cuboid extends Object3D {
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
