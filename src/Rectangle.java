class Rect {
    double length;
    double width;

    double calculateArea() {
        return length * width;
    }

    double calculateParameter() {
        return 2 * (length * width);
    }
}

public class Rectangle {
    public static void main(String[] args) {

        Rect r1 = new Rect();
        r1.length = 34;
        r1.width = 43;

        System.out.println("Rectangle Area: "+r1.calculateArea());
        System.out.println("Rectangle Parameter: "+r1.calculateParameter());

    }

}
