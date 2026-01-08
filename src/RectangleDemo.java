import java.util.Scanner;

class Rectangle {
    double length;
    double breadth;

    // Default constructor
    Rectangle() {
        length = 0;
        breadth = 0;
    }

    // Parameterized constructor
    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    void area() {
        double area = length * breadth;
        System.out.println("Area of Rectangle = " + area);
    }
}

public class RectangleDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Using default constructor
        Rectangle r1 = new Rectangle();
        System.out.println("Using Default Constructor:");
        r1.area();

        // Using parameterized constructor
        System.out.print("\nEnter length: ");
        double l = sc.nextDouble();
        System.out.print("Enter breadth: ");
        double b = sc.nextDouble();

        Rectangle r2 = new Rectangle(l, b);
        System.out.println("Using Parameterized Constructor:");
        r2.area();

        sc.close();
    }
}

