package physics;

public class ForceCalculator {

    private double strength;
    private double softening;

    public ForceCalculator(double strength, double softening) {
        this.strength = strength;
        this.softening = softening;
    }

    public Vector calculateForce(Particle a, Particle b) {

        // Richtung von A nach B
        Vector direction = b.getPosition().subtract(a.getPosition());

        // Abstand zwischen den Partikeln
        double distanceSquared = direction.x * direction.x
                + direction.y * direction.y;

        // Verhindert extrem große Kräfte bei sehr kleinen Abständen
        double softenedDistanceSquared =
                distanceSquared + softening * softening;

        // Wechselwirkung der beiden Typen
        double interaction = a.getType() * b.getType();

        // Kraftvektor berechnen
        double factor = -strength * interaction
                / Math.pow(softenedDistanceSquared, 1.5);

        return direction.multiply(factor);
    }
}