package org.prince.geometry;

/*
 * This class represents a single point in 2D space.
 *
 * Each point has:
 *   - an x coordinate
 *   - a y coordinate
 *
 * It also includes a method to calculate the distance
 * between two points using the distance formula.
 */
public class Point {

    // X coordinate of the point
    public double x;

    // Y coordinate of the point
    public double y;

    /*
     * Constructor - used to create a point with given (x, y)
     * Example: Point p = new Point(3.0, 4.0);
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /*
     * This method calculates the distance between
     * the current point and another point "p".
     *
     * Formula used:
     * distance = √((x2 - x1)² + (y2 - y1)²)
     */
    public double distance(Point p) {
        double dx = this.x - p.x; // difference in x
        double dy = this.y - p.y; // difference in y
        return Math.sqrt(dx * dx + dy * dy); // Pythagoras theorem
    }

    /*
     * Optional: This method returns a string representation
     * of the point for printing (e.g. (3.0, 4.0))
     */
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
