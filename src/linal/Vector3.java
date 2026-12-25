package linal;

public class Vector3 {
    public final double x, y, z;

    public Vector3(double x, double y, double z) { this.x = x; this.y = y; this.z = z; }

    public Vector3 add(Vector3 v) { return new Vector3(this.x + v.x, this.y + v.y, this.z + v.z); }
    public Vector3 sub(Vector3 v) { return new Vector3(this.x - v.x, this.y - v.y, this.z - v.z); }
    public Vector3 mul(double scalar) { return new Vector3(this.x * scalar, this.y * scalar, this.z * scalar); }

    public Vector3 div(double scalar) {
        if (scalar == 0) throw new ArithmeticException("Деление на ноль");
        return new Vector3(this.x / scalar, this.y / scalar, this.z / scalar);
    }

    public double length() { return Math.sqrt(x * x + y * y + z * z); }

    public Vector3 normalize() {
        double len = length();
        if (len == 0) throw new ArithmeticException("Нулевой вектор нельзя нормализовать");
        return new Vector3(x / len, y / len, z / len);
    }

    public double dot(Vector3 v) { return this.x * v.x + this.y * v.y + this.z * v.z; }

    public Vector3 cross(Vector3 v) {
        return new Vector3(
                this.y * v.z - this.z * v.y,
                this.z * v.x - this.x * v.z,
                this.x * v.y - this.y * v.x
        );
    }

    @Override
    public String toString() { return String.format("Vector3(%.2f, %.2f, %.2f)", x, y, z); }
}