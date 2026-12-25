package linal;

public class Vector4 {
    public final double x, y, z, w;

    public Vector4(double x, double y, double z, double w) { this.x = x; this.y = y; this.z = z; this.w = w; }

    public Vector4 add(Vector4 v) { return new Vector4(this.x + v.x, this.y + v.y, this.z + v.z, this.w + v.w); }
    public Vector4 sub(Vector4 v) { return new Vector4(this.x - v.x, this.y - v.y, this.z - v.z, this.w - v.w); }
    public Vector4 mul(double scalar) { return new Vector4(this.x * scalar, this.y * scalar, this.z * scalar, this.w * scalar); }

    public Vector4 div(double scalar) {
        if (scalar == 0) throw new ArithmeticException("Деление на ноль");
        return new Vector4(this.x / scalar, this.y / scalar, this.z / scalar, this.w / scalar);
    }

    public double length() { return Math.sqrt(x * x + y * y + z * z + w * w); }

    public Vector4 normalize() {
        double len = length();
        if (len == 0) throw new ArithmeticException("Нулевой вектор нельзя нормализовать");
        return new Vector4(x / len, y / len, z / len, w / len);
    }

    public double dot(Vector4 v) { return this.x * v.x + this.y * v.y + this.z * v.z + this.w * v.w; }

    @Override
    public String toString() { return String.format("Vector4(%.2f, %.2f, %.2f, %.2f)", x, y, z, w); }
}