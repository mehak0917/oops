package JavaClassDObject.Level1;

class Circle {
    double radius;

    // Constructor
    Circle(double radius) {
        this.radius = radius;
    }

    // Method to display area and circumference
    void displayAreaAndCircumference() {
        double area = Math.PI * radius * radius;
        double circumference = 2 * Math.PI * radius;
        System.out.println("Radius         : " + radius);
        System.out.println("Area           : " + area);
        System.out.println("Circumference  : " + circumference);
    }

    public static void main(String[] args) {
        Circle c = new Circle(7.5);
        c.displayAreaAndCircumference();
    }
}

