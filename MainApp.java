package geometry3d;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;

public class MainApp extends JPanel implements KeyListener {
    private ObjectData originalData;
    private ObjectData currentData;
    private double posX = 250;
    private double posY = 250;
    private double angle = 0;
    private double speed = 5;
    private double rotationSpeed = Math.PI / 16;

    public MainApp(ObjectData data) {
        this.originalData = data;
        this.currentData = copyObjectData(data);
        setPreferredSize(new Dimension(500, 500));
        setFocusable(true);
        addKeyListener(this);
        updateCarPosition();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int height = getHeight();
        
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2d.setColor(new Color(0, 100, 200));
        g2d.setStroke(new BasicStroke(3.0f));
        
        for (int i = 0; i < 4 && i < currentData.edges.size(); i++) {
            Edge e = currentData.edges.get(i);
            g2d.drawLine(
                (int)e.point1.x, height - (int)e.point1.y,
                (int)e.point2.x, height - (int)e.point2.y
            );
        }
        
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2.0f));
        
        for (int i = 4; i < 12 && i < currentData.edges.size(); i++) {
            Edge e = currentData.edges.get(i);
            g2d.drawLine(
                (int)e.point1.x, height - (int)e.point1.y,
                (int)e.point2.x, height - (int)e.point2.y
            );
        }
        
        g2d.setColor(Color.GRAY);
        g2d.setStroke(new BasicStroke(1.5f));
        
        for (int i = 12; i < currentData.edges.size(); i++) {
            Edge e = currentData.edges.get(i);
            g2d.drawLine(
                (int)e.point1.x, height - (int)e.point1.y,
                (int)e.point2.x, height - (int)e.point2.y
            );
        }
    }
    
    private ObjectData copyObjectData(ObjectData data) {
        List<Point2> newPoints = new ArrayList<>();
        for (Point2 p : data.points) {
            newPoints.add(new Point2(p.x, p.y));
        }
        
        List<Edge> newEdges = new ArrayList<>();
        for (Edge e : data.edges) {
            int index1 = data.points.indexOf(e.point1);
            int index2 = data.points.indexOf(e.point2);
            newEdges.add(new Edge(newPoints.get(index1), newPoints.get(index2)));
        }
        
        return new ObjectData(newPoints, newEdges);
    }
    
    private void updateCarPosition() {
        double centerX = 0, centerY = 0;
        for (Point2 p : originalData.points) {
            centerX += p.x;
            centerY += p.y;
        }
        centerX /= originalData.points.size();
        centerY /= originalData.points.size();
        
        for (int i = 0; i < originalData.points.size(); i++) {
            Point2 originalPoint = originalData.points.get(i);
            Point2 currentPoint = currentData.points.get(i);
            
            double x = originalPoint.x - centerX;
            double y = originalPoint.y - centerY;
            
            double rotatedX = x * Math.cos(angle) - y * Math.sin(angle);
            double rotatedY = x * Math.sin(angle) + y * Math.cos(angle);
            
            currentPoint.x = (int)(rotatedX + posX);
            currentPoint.y = (int)(rotatedY + posY);
        }
        
        repaint();
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W:
                posX += speed * Math.cos(angle);
                posY += speed * Math.sin(angle);
                break;
            case KeyEvent.VK_S:
                posX -= speed * Math.cos(angle);
                posY -= speed * Math.sin(angle);
                break;
            case KeyEvent.VK_A:
                angle -= rotationSpeed;
                break;
            case KeyEvent.VK_D:
                angle += rotationSpeed;
                break;
        }
        updateCarPosition();
    }
    
    @Override
    public void keyReleased(KeyEvent e) {}
    
    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        List<Point2> points = new ArrayList<>();
        
        points.add(new Point2(-30, -10));
        points.add(new Point2(30, -10));
        points.add(new Point2(30, 15));
        points.add(new Point2(-30, 15));
        
        points.add(new Point2(-25, -20));
        points.add(new Point2(-15, -20));
        points.add(new Point2(-15, -5));
        points.add(new Point2(-25, -5));
        
        points.add(new Point2(15, -20));
        points.add(new Point2(25, -20));
        points.add(new Point2(25, -5));
        points.add(new Point2(15, -5));

        List<Edge> edges = new ArrayList<>();
        
        edges.add(new Edge(points.get(0), points.get(1)));
        edges.add(new Edge(points.get(1), points.get(2)));
        edges.add(new Edge(points.get(2), points.get(3)));
        edges.add(new Edge(points.get(3), points.get(0)));
        
        edges.add(new Edge(points.get(4), points.get(5)));
        edges.add(new Edge(points.get(5), points.get(6)));
        edges.add(new Edge(points.get(6), points.get(7)));
        edges.add(new Edge(points.get(7), points.get(4)));
        
        edges.add(new Edge(points.get(8), points.get(9)));
        edges.add(new Edge(points.get(9), points.get(10)));
        edges.add(new Edge(points.get(10), points.get(11)));
        edges.add(new Edge(points.get(11), points.get(8)));
        
        edges.add(new Edge(points.get(0), points.get(7)));
        edges.add(new Edge(points.get(1), points.get(11)));
        
        edges.add(new Edge(points.get(3), points.get(2)));

        ObjectData objData = new ObjectData(points, edges);

        JFrame frame = new JFrame("🚗 Carrito Cuadrado con Ruedas - W/S: Avanzar/Retroceder, A/D: Rotar");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        MainApp app = new MainApp(objData);
        frame.add(app);
        frame.pack();
        frame.setVisible(true);
        app.requestFocusInWindow();
    }
}
