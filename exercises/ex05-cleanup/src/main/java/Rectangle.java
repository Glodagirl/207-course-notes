public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double w,double h){
        this.width=w;
        this.height=h;
    }

    /**
     * Calculates the area of the rectangle.
     *
     * @return the area of the rectangle
     */
    public double area() {
        return width * height;
    }
    /**
     * scales the rectangle
     * @param factor the scale factor
     */
    public void scale(double factor){
        width = width * factor;
        height = height * factor;
    }

    /**
     * Checks wether this rectangle is larger than the other
     *
     * @param other the rectangle to compare with
     * @return true if this rectangle has a greater area
     */

    public boolean isLargerThan(Rectangle other){
        if(area() > other.area())
            return true;
        else
            return false;
    }
}
