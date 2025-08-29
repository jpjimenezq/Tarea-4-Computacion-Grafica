package geometry3d;

import java.util.List;

public class ObjectData {
    public List<Point2> points;
    public List<Edge> edges;

    public ObjectData(List<Point2> points, List<Edge> edges) {
        this.points = points;
        this.edges = edges;
    }
}
