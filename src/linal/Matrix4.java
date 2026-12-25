package linal;

public class Matrix4 {
    public final double[][] m = new double[4][4];

    public Matrix4() {}

    public static Matrix4 identity() {
        Matrix4 mat = new Matrix4();
        for (int i = 0; i < 4; i++) mat.m[i][i] = 1.0;
        return mat;
    }

    public Matrix4 add(Matrix4 other) {
        Matrix4 res = new Matrix4();
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                res.m[i][j] = this.m[i][j] + other.m[i][j];
        return res;
    }

    public Matrix4 sub(Matrix4 other) {
        Matrix4 res = new Matrix4();
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                res.m[i][j] = this.m[i][j] - other.m[i][j];
        return res;
    }

    public Vector4 mul(Vector4 v) {
        return new Vector4(
                m[0][0]*v.x + m[0][1]*v.y + m[0][2]*v.z + m[0][3]*v.w,
                m[1][0]*v.x + m[1][1]*v.y + m[1][2]*v.z + m[1][3]*v.w,
                m[2][0]*v.x + m[2][1]*v.y + m[2][2]*v.z + m[2][3]*v.w,
                m[3][0]*v.x + m[3][1]*v.y + m[3][2]*v.z + m[3][3]*v.w
        );
    }

    public Matrix4 mul(Matrix4 other) {
        Matrix4 res = new Matrix4();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 4; k++) {
                    res.m[i][j] += this.m[i][k] * other.m[k][j];
                }
            }
        }
        return res;
    }

    public Matrix4 transpose() {
        Matrix4 res = new Matrix4();
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                res.m[i][j] = this.m[j][i];
        return res;
    }
}