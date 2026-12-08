public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructor
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * return the area
     * @post area = width * height
     */
    public double area(){
        return width * height;
    }

    /**
     * scales the rectangle
     * @param factor
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }

    /**
     * compare the area of the rectangle
     * @param other
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
        }
    }
}
