public abstract class Object3D {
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
