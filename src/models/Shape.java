package models;
import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        points.add(point);
    }
    public double calculatePerimeter() {
        double perimeter = 0;

        for (int i = 0; i < points.size() - 1; i++) {
            perimeter += points.get(i).distance(points.get(i + 1));
        }

        if (points.size() > 1) {
            perimeter += points.get(points.size() - 1).distance(points.get(0));
        }

        return perimeter;
    }
    // getAverageSide()
    public double getAverageSide() {
        if (points.size() < 2) {
            return 0;
        }

        return calculatePerimeter() / points.size();
    }

    // getLongestSide()
    public double getLongestSide() {
        double longest = 0;

        for (int i = 0; i < points.size() - 1; i++) {
            double side = points.get(i).distance(points.get(i + 1));

            if (side > longest) {
                longest = side;
            }
        }
        if (points.size() > 1) {
            double side = points.get(points.size() - 1).distance(points.get(0));

            if (side > longest) {
                longest = side;
            }
        }
        return longest;
    }
}
