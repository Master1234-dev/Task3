package linal;

public class Vector2 {
    public final double x, y;

    public Vector2(double x, double y) { this.x = x; this.y = y; }

    public Vector2 add(Vector2 v) { return new Vector2(this.x + v.x, this.y + v.y); }
    public Vector2 sub(Vector2 v) { return new Vector2(this.x - v.x, this.y - v.y); }
    public Vector2 mul(double scalar) { return new Vector2(this.x * scalar, this.y * scalar); }

    public Vector2 div(double scalar) {
        if (scalar == 0) throw new ArithmeticException("Деление на ноль");
        return new Vector2(this.x / scalar, this.y / scalar);
    }

    public double length() { return Math.sqrt(x * x + y * y); }

    public Vector2 normalize() {
        double len = length();
        if (len == 0) throw new ArithmeticException("Нулевой вектор нельзя нормализовать");
        return new Vector2(x / len, y / len);
    }

    public double dot(Vector2 v) { return this.x * v.x + this.y * v.y; }

    @Override
    public String toString() { return String.format("Vector2(%.2f, %.2f)", x, y); }
}