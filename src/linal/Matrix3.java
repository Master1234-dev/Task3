package linal;

public class Matrix3 {
    public final double[][] m = new double[3][3];

    public Matrix3() {}

    public static Matrix3 identity() {
        Matrix3 mat = new Matrix3();
        mat.m[0][0] = mat.m[1][1] = mat.m[2][2] = 1.0;
        return mat;
    }

    public Matrix3 add(Matrix3 other) {
        Matrix3 res = new Matrix3();
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                res.m[i][j] = this.m[i][j] + other.m[i][j];
        return res;
    }

    public Matrix3 sub(Matrix3 other) {
        Matrix3 res = new Matrix3();
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                res.m[i][j] = this.m[i][j] - other.m[i][j];
        return res;
    }

    public Vector3 mul(Vector3 v) {
        return new Vector3(
                m[0][0]*v.x + m[0][1]*v.y + m[0][2]*v.z,
                m[1][0]*v.x + m[1][1]*v.y + m[1][2]*v.z,
                m[2][0]*v.x + m[2][1]*v.y + m[2][2]*v.z
        );
    }

    public Matrix3 mul(Matrix3 other) {
        Matrix3 res = new Matrix3();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    res.m[i][j] += this.m[i][k] * other.m[k][j];
                }
            }
        }
        return res;
    }

    public Matrix3 transpose() {
        Matrix3 res = new Matrix3();
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                res.m[i][j] = this.m[j][i];
        return res;
    }
}