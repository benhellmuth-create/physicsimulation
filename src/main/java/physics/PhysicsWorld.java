package physics;

import java.util.ArrayList;
import java.util.List;

public class PhysicsWorld {

    private List<Particle> particles;
    private ForceCalculator forceCalculator;

    public PhysicsWorld() {
        particles = new ArrayList<>();

        // Stärke der Wechselwirkung und Softening
        forceCalculator = new ForceCalculator(900, 300);
    }

    // Partikel zur Welt hinzufügen
    public void addParticle(Particle particle) {
        particles.add(particle);
    }

    // Alle Partikel zurückgeben
    public List<Particle> getParticles() {
        return particles;
    }

    // Physik für einen Zeitschritt berechnen
    public void update(double deltaTime) {

        // Kräfte für jedes Partikel zunächst auf null setzen
        Vector[] forces = new Vector[particles.size()];

        for (int i = 0; i < particles.size(); i++) {
            forces[i] = new Vector(0, 0);
        }

        // Wechselwirkungen zwischen allen Partikeln berechnen
        for (int i = 0; i < particles.size(); i++) {

            for (int j = i + 1; j < particles.size(); j++) {

                Particle a = particles.get(i);
                Particle b = particles.get(j);

                Vector force = forceCalculator.calculateForce(a, b);

                // Newtons drittes Gesetz:
                // Kraft auf A und B sind entgegengesetzt
                forces[i] = forces[i].add(force);
                forces[j] = forces[j].subtract(force);
            }
        }

        // Beschleunigung berechnen und Partikel aktualisieren
        for (int i = 0; i < particles.size(); i++) {

            Particle particle = particles.get(i);

            Vector acceleration = forces[i].multiply(
                    1.0 / particle.getMass()
            );

            particle.setAcceleration(acceleration);

            particle.update(deltaTime);
        }
    }
}
