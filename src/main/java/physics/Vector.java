package physics;


public class Vector {

    public double x;
    public double y;

    public Vector(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Zwei Vektoren addieren
    public Vector add(Vector other) {
        return new Vector(
                this.x + other.x,
                this.y + other.y
        );
    }

    // Zwei Vektoren subtrahieren
    public Vector subtract(Vector other) {
        return new Vector(
                this.x - other.x,
                this.y - other.y
        );
    }

    // Vektor mit einer Zahl multiplizieren
    public Vector multiply(double scalar) {
        return new Vector(
                this.x * scalar,
                this.y * scalar
        );
    }

    // Länge des Vektors berechnen
    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    // Einheitsvektor berechnen
    public Vector normalize() {
        double len = length();

        if (len == 0) {
            return new Vector(0, 0);
        }

        return new Vector(x / len, y / len);
    }
}
