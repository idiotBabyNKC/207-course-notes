/**
 * A class of Rectangle objects.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a Rectangle object.
   *
   * @param w is the width.
   * @param h is the height.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of a rectangle.
   *
   * @return the area.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor is the scaling factor.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares which rectangle is larger.
   *
   * @param other is the rectangle compared to.
   * @return True if the rectangle compared to is smaller and False otherwise.
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
