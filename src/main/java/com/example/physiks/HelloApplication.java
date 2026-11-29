package com.example.physiks;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.paint.Color;
import physics.Particle;
import physics.PhysicsWorld;
import physics.Vector;
import rendering.Renderer;

import java.io.IOException;

//public class HelloApplication extends Application {
 //   @Override
 /*     public void start(Stage stage) throws IOException {
        Canvas canvas = new Canvas(1000, 700);
       GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.BLACK);
         gc.fillRect(0, 0, 1000, 700);
        gc.setFill(Color.CYAN);
        gc.fillOval(480, 330, 40, 40);
        Renderer renderer = new Renderer(1000, 700);
        renderer.clear();
        renderer.drawParticle(300, 300, 25, Color.CYAN);
        renderer.drawParticle(500, 300, 35, Color.RED);
        renderer.drawParticle(700, 300, 20, Color.LIME);
        Pane root = new Pane(renderer.getCanvas());
        Scene scene = new Scene(root, 1100, 750);
        stage.setTitle("2d physics");
        stage.setScene(scene);
        stage.show();
    }
} */

public class HelloApplication extends Application {

    private static final double WIDTH = 1000;
    private static final double HEIGHT = 700;

    private PhysicsWorld world;
    private Renderer renderer;

    @Override
    public void start(Stage stage) {

        // Physik-Welt erstellen
        world = new PhysicsWorld();

        // Renderer erstellen
        renderer = new Renderer(WIDTH, HEIGHT);



        // JavaFX-Fenster erstellen
        Pane root = new Pane(renderer.getCanvas());

        Scene scene = new Scene(root, WIDTH, HEIGHT);

        stage.setTitle("Physics Engine 2D");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        Slider anzahlParticel = new Slider(1,10,1);
        anzahlParticel.setShowTickLabels(true);
        anzahlParticel.setShowTickMarks(true);
        anzahlParticel.setMajorTickUnit(1);
        anzahlParticel.setBlockIncrement(0);
        anzahlParticel.setSnapToTicks(true);
        root.getChildren().add(anzahlParticel);
        anzahlParticel.setLayoutX(400);
        anzahlParticel.setLayoutY(300);
        Button partikelanzahl = new Button("Partikelanzahl waehlen");
        partikelanzahl.setLayoutX(600);
        partikelanzahl.setLayoutY(300);
        root.getChildren().add(partikelanzahl);
        partikelanzahl.setOnAction( event -> {
            int anzahl = (int) Math.round(anzahlParticel.getValue());

            for(int i = 0; i < anzahl; i++) {

                double x = 50 + Math.random() * (WIDTH - 100);
                double y = 50 + Math.random() * (HEIGHT - 100);

                int type = Math.random() < 0.5 ? 1 : -1;

                world.addParticle(
                        new Particle(new Vector(x, y), 10, 20, type)
                );
            }
        });
        Button start = new Button("simutlation starten");
        start.setLayoutX(400);
        start.setLayoutY(400);
        root.getChildren().add(start);
        start.setOnAction( event -> {
            startSimulation();
            root.getChildren().remove(start);
            root.getChildren().remove(partikelanzahl);
            root.getChildren().remove(anzahlParticel);
        });

    }


    private void startSimulation() {

        AnimationTimer timer = new AnimationTimer() {

            private long lastTime = 0;

            @Override
            public void handle(long now) {

                if (lastTime == 0) {
                    lastTime = now;
                    return;
                }

                // Zeit seit dem letzten Frame in Sekunden
                double deltaTime = (now - lastTime) / 1_000_000.0;

                lastTime = now;

                // Physik aktualisieren
                world.update(deltaTime);

                // Bildschirm neu zeichnen
                renderer.clear();

                for (Particle particle : world.getParticles()) {

                    renderer.drawParticle(
                            particle.getPosition().x,
                            particle.getPosition().y,
                            particle.getRadius(),
                            particle.getType() > 0 ? Color.CYAN : Color.RED
                    );
                }
            }
        };

        timer.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


