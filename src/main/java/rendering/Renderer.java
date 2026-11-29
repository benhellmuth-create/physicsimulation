package rendering;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Renderer {

    private final Canvas canvas;
    private final GraphicsContext gc;

    // Konstruktor
    public Renderer(double width, double height) {

        canvas = new Canvas(width, height);

        gc = canvas.getGraphicsContext2D();
    }

    // Zeichenfläche zurückgeben
    public Canvas getCanvas() {
        return canvas;
    }

    // Gesamte Zeichenfläche aktualisieren
    public void clear() {

        gc.setFill(Color.BLACK);

        gc.fillRect(
                0,
                0,
                canvas.getWidth(),
                canvas.getHeight()
        );
    }

    // Eine Kugel zeichnen
    public void drawParticle(
            double x,
            double y,
            double radius,
            Color color
    ) {

        gc.setFill(color);

        gc.fillOval(
                x - radius,
                y - radius,
                radius * 2,
                radius * 2
        );
    }
}
