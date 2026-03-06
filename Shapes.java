class Rectangle {
    int width, height;

    public Rectangle(int w, int h) {
        width = w;
        height = h;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Rectangle) {
            Rectangle rect = (Rectangle) obj;
            return (this.width == rect.width && this.height == rect.height);
        }
        
        return false;
    }
    public String toString() {
        return "rectangle [width=" + width + ", height=" + height + "]";
    }
}
class Square extends Rectangle {
    public Square(int side) {
        super(side, side);
    }
    
    //to sting makes it better for display i think
    public String toString() {
        return "Square [side=" + width + "]";
    }
}

public class Shapes {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5, 10);
        Rectangle r2 = new Rectangle(15, 10);
        Rectangle r3 = new Rectangle(5, 10);
        
        System.out.println("r1 vs r2 (different dimensions): " + r1.equals(r2));
        System.out.println("r1 vs r3 (same dimensions): " + r1.equals(r3));
        
        Object o1 = new Rectangle(5, 10);
        Object o2 = new Rectangle(15, 15);
        Object o3 = new Square(15);
        
        System.out.println("o1 (rectangle 5x10) vs o2 (rectangle 15x15): " + o1.equals(o2));
        System.out.println("o1 (rectangle 5x10) vs o3 (Square 15): " + o1.equals(o3));
        System.out.println("o2 (Rectangle 15x15) vs o3 (square 15): " + o2.equals(o3));

        System.out.println("o1 vs null: " + o1.equals(null));
        System.out.println("o1 vs itself: " + o1.equals(o1));
        System.out.println("o1 is: " + o1);
        System.out.println("o2 is: " + o2);
        System.out.println("o3 is: " + o3);
        
        Rectangle r4 = new Rectangle(15, 15);
        Square s1 = new Square(15);
        System.out.println("\nrectangle 15x15 vs square 15: " + r4.equals(s1));
        System.out.println("square 15 vs rectangle 15x15: " + s1.equals(r4));
    }
}