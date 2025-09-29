public enum ShapeType {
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
