package physics;

public class Particle {

    private Vector position;
    private Vector velocity;
    private Vector acceleration;

    private double mass;
    private double radius;

    private int type;

    public Particle(Vector position, double mass, double radius, int type) {
        this.position = position;
        this.velocity = new Vector(0, 0);
        this.acceleration = new Vector(0, 0);

        this.mass = mass;
        this.radius = radius;
        this.type = type;
    }

    public Vector getPosition() {
        return position;
    }

    public Vector getVelocity() {
        return velocity;
    }

    public Vector getAcceleration() {
        return acceleration;
    }

    public double getMass() {
        return mass;
    }

    public double getRadius() {
        return radius;
    }

    public int getType() {
        return type;
    }

    public void setAcceleration(Vector acceleration) {
        this.acceleration = acceleration;
    }

    public void update(double deltaTime) {
        velocity = velocity.add(
                acceleration.multiply(deltaTime)
        );

        position = position.add(
                velocity.multiply(deltaTime)
        );
    }

}