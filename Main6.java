interface Movable {
    void moveUp();
    void moveDown();
    void moveLeft();
    void moveRight();
}

class Point implements Movable {
    private int x;
    private int y;
    
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    // getter and setterrs
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public void setX(int x) {
        this.x = x;
    }
    
    public void setY(int y) {
        this.y = y;
    }
    
    @Override
    public void moveUp() {
        y++;
    }
    
    @Override
    public void moveDown() {
        y--;
    }
    
    @Override
    public void moveLeft() {
        x--;
    }
    
    @Override
    public void moveRight() {
        x++;
    }

    public void display() {
        System.out.println("point (" + x + ", " + y + ")");
    }
}
class Segment implements Movable {
    private Point startPoint;
    private Point endPoint;
    public Segment(Point start, Point end) {
        this.startPoint = start;
        this.endPoint = end;
    }
    
    // getters and setters
    public Point getStartPoint() {
        return startPoint;
    }
    
    public Point getEndPoint() {
        return endPoint;
    }
    
    public void setStartPoint(Point start) {
        this.startPoint = start;
    }
    
    public void setEndPoint(Point end) {
        this.endPoint = end;
    }
    
    @Override
    public void moveUp() {
        startPoint.moveUp();
        endPoint.moveUp();
    }
    
    @Override
    public void moveDown() {
        startPoint.moveDown();
        endPoint.moveDown();
    }
    
    @Override
    public void moveLeft() {
        startPoint.moveLeft();
        endPoint.moveLeft();
    }
    
    @Override
    public void moveRight() {
        startPoint.moveRight();
        endPoint.moveRight();
    }
    // calc (it stands forr calculator)
    public double length() {
        int dx = endPoint.getX() - startPoint.getX();
        int dy = endPoint.getY() - startPoint.getY();
        return Math.sqrt(dx*dx + dy*dy);
    }
    
    public void display() {
        System.out.println("segment from(" + startPoint.getX() + ", " + startPoint.getY() + ") to (" + endPoint.getX() + ", " + endPoint.getY() + ")");
        System.out.println("length: " + length());
    }
}

public class Main6 {
    public static void main(String[] args) {
        Point p1 = new Point(3, 4);
        System.out.println("init point");
        p1.display();
        
        p1.moveUp();
        System.out.println("moving up:");
        p1.display();
        
        p1.moveRight();
        System.out.println("moving right:");
        p1.display();
        
        p1.moveDown();
        System.out.println("moving down:");
        p1.display();
        
        p1.moveLeft();
        System.out.println("moving left:");
        p1.display();
        
        Point p2 = new Point(1, 1);
        Point p3 = new Point(4, 5);
        Segment seg = new Segment(p2, p3);
        
        System.out.println("init segment:");
        seg.display();
        
        seg.moveUp();
        System.out.println("\nmoving up:");
        seg.display();
        
        seg.moveRight();
        System.out.println("\nmoving right");
        seg.display();
        
        seg.moveDown();
        System.out.println("\nmoving down:");
        seg.display();
        
        seg.moveLeft();
        System.out.println("\nmoving left:");
        seg.display();
        
        Point pointA = new Point(0, 0);
        Point pointB = new Point(5, 5);
        Segment seg2 = new Segment(pointA, pointB);
        
        System.out.println("original segment:");
        seg2.display();
        
        pointA.moveRight();
        pointA.moveUp();   
        System.out.println("moving only start point directly:");
        seg2.display();
    }
}