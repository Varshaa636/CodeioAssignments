package Week3;

public class Rectangle {
    private int length;             // attributes
    private int breadth;

    Rectangle(int l,int b){         // constructor
        length=l;
        breadth=b;
    }
    public int area(){               // methods
        return length*breadth;
    }
    public int perimeter(){
        return 2*(length+breadth);
    }

    public static void main(String[] args) {
        Rectangle r1=new Rectangle(4,3);
        Rectangle r2=new Rectangle(6,2);     // objects created
        System.out.println("Rectangle 1 Area: " + r1.area());
        System.out.println("Rectangle 1 Perimeter: " + r1.perimeter());
        System.out.println("Rectangle 2 Area: "+r2.area());
        System.out.println("Rectangle 2 Perimeter: " + r2.perimeter());
    }
}
