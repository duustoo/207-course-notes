/**
 * represents a 2D rectangle defined by its width and height
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * scales the rectangle.
     * @param w the inital width of rectangle
     * @param h the inital height of rectangle
     */
    public Rectangle(double w,double h) {
        this.width=w;
        this.height=h;
    }

    /**
     * returns area of rectangle
     * @return area of rectangle
     */
    public double area() {
        return width * height;
    }

    /**
     * scales the rectangle.
     * @param factor as factor we are scaling the rectangle with
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }

    /**
     * compares the sizes of rectangle w/ another rectangle
     * @param other as the other Rectangle we are comparing
     * @return true if rectangle's area is greater than the other rectangle, false otherwise
     */
    public boolean isLargerThan(Rectangle other) {
        if(area() > other.area())
            return true;
        else
            return false;
    }
}
