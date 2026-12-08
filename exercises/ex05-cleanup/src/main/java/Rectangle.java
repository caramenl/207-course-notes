/**
 * Represents a rectangle.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs rectangle with given dimensions.
   *
   * @param w is width
   * @param h is height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of rectangle with given dimensions.
   *
   * @return the area of rectangle.
   */
  public double area() {

    return width * height;
  }

  /**
   * scales the rectangle by factor.
   *
   * @param factor the scaling factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Determine whether rectangle is larger than other one.
   *
   * @param other rectangle to compare with
   * @return whether current rectangle is larger than other
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
