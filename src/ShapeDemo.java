public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle("Red", 2.0),
                new Rectangle("Blue", 4.0, 6.0),
                new Triangle("Green", 3.0, 4.0, 5.0),
                new Circle("Yellow", 2.5),
                new Rectangle("Orange", 10.0, 2.0),
                new Triangle("Purple", 7.0, 8.0, 5.0)
        };

        double totalArea = 0;

        System.out.println("Shape Information:");
        System.out.println("------------------------------------------------------------------");
        for (Shape s : shapes) {
            s.displayInfo();
            totalArea += s.getArea();
        }
        System.out.println("------------------------------------------------------------------");

        Shape largest = findLargest(shapes);
        System.out.print("Shape with Largest Area: ");
        largest.displayInfo();

        System.out.printf("Total Combined Area of all shapes: %.2f%n", totalArea);
    }

    public static Shape findLargest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) return null;

        Shape largest = shapes[0];
        for (Shape s : shapes) {
            if (s.getArea() > largest.getArea()) {
                largest = s;
            }
        }
        return largest;
    }
}