package linal;

public class Tests {

    private static final double EPSILON = 1e-6;

    private static void check(double expected, double actual, String description) {
        if (Math.abs(expected - actual) < EPSILON) {
            System.out.println("[OK]   " + description + " = " + actual);
        } else {
            System.out.println("[FAIL] " + description + " | ожидалось " + expected + ", получено " + actual);
        }
    }

    private static void check(Vector2 expected, Vector2 actual, String description) {
        boolean ok = Math.abs(expected.x - actual.x) < EPSILON &&
                Math.abs(expected.y - actual.y) < EPSILON;
        if (ok) {
            System.out.println("[OK]   " + description + " = " + actual);
        } else {
            System.out.println("[FAIL] " + description + " | ожидалось " + expected + ", получено " + actual);
        }
    }

    private static void check(Vector3 expected, Vector3 actual, String description) {
        boolean ok = Math.abs(expected.x - actual.x) < EPSILON &&
                Math.abs(expected.y - actual.y) < EPSILON &&
                Math.abs(expected.z - actual.z) < EPSILON;
        if (ok) {
            System.out.println("[OK]   " + description + " = " + actual);
        } else {
            System.out.println("[FAIL] " + description + " | ожидалось " + expected + ", получено " + actual);
        }
    }

    private static void check(Vector4 expected, Vector4 actual, String description) {
        boolean ok = Math.abs(expected.x - actual.x) < EPSILON &&
                Math.abs(expected.y - actual.y) < EPSILON &&
                Math.abs(expected.z - actual.z) < EPSILON &&
                Math.abs(expected.w - actual.w) < EPSILON;
        if (ok) {
            System.out.println("[OK]   " + description + " = " + actual);
        } else {
            System.out.println("[FAIL] " + description + " | ожидалось " + expected + ", получено " + actual);
        }
    }

    public static void testVectors() {
        System.out.println("\n--- Векторы ---");

        Vector2 v2a = new Vector2(1, 2);
        Vector2 v2b = new Vector2(3, 4);
        check(new Vector2(4, 6), v2a.add(v2b), "Vector2.add: (1, 2) + (3, 4)");
        check(new Vector2(-2, -2), v2a.sub(v2b), "Vector2.sub: (1, 2) - (3, 4)");
        check(new Vector2(2, 4), v2a.mul(2), "Vector2.mul: (1, 2) * 2");
        check(new Vector2(0.5, 1), v2a.div(2), "Vector2.div: (1, 2) / 2");
        check(11, v2a.dot(v2b), "Vector2.dot: (1, 2) · (3, 4)");
        check(5, new Vector2(3, 4).length(), "Vector2.length: |(3, 4)|");
        check(1, new Vector2(3, 4).normalize().length(), "Vector2.normalize: |(3, 4)/5|");

        Vector3 v3a = new Vector3(1, 2, 3);
        Vector3 v3b = new Vector3(4, 5, 6);
        check(new Vector3(5, 7, 9), v3a.add(v3b), "Vector3.add: (1, 2, 3) + (4, 5, 6)");
        check(new Vector3(-3, -3, -3), v3a.sub(v3b), "Vector3.sub: (1, 2, 3) - (4, 5, 6)");
        check(new Vector3(2, 4, 6), v3a.mul(2), "Vector3.mul: (1, 2, 3) * 2");
        check(new Vector3(0.5, 1, 1.5), v3a.div(2), "Vector3.div: (1, 2, 3) / 2");
        check(32, v3a.dot(v3b), "Vector3.dot: (1, 2, 3) · (4, 5, 6)");
        check(new Vector3(-3, 6, -3), v3a.cross(v3b), "Vector3.cross: (1, 2, 3) × (4, 5, 6)");
        check(5, new Vector3(3, 4, 0).length(), "Vector3.length: |(3, 4, 0)|");
        check(1, new Vector3(3, 4, 0).normalize().length(), "Vector3.normalize: |(3, 4, 0)/5|");

        Vector4 v4a = new Vector4(1, 2, 3, 4);
        Vector4 v4b = new Vector4(4, 3, 2, 1);
        check(new Vector4(5, 5, 5, 5), v4a.add(v4b), "Vector4.add: (1, 2, 3, 4) + (4, 3, 2, 1)");
        check(new Vector4(-3, -1, 1, 3), v4a.sub(v4b), "Vector4.sub: (1, 2, 3, 4) - (4, 3, 2, 1)");
        check(new Vector4(2, 4, 6, 8), v4a.mul(2), "Vector4.mul: (1, 2, 3, 4) * 2");
        check(new Vector4(0.5, 1, 1.5, 2), v4a.div(2), "Vector4.div: (1, 2, 3, 4) / 2");
        check(20, v4a.dot(v4b), "Vector4.dot: (1, 2, 3, 4) · (4, 3, 2, 1)");
        check(5, new Vector4(1, 2, 2, 4).length(), "Vector4.length: |(1, 2, 2, 4)|");
        check(1, new Vector4(1, 2, 2, 4).normalize().length(), "Vector4.normalize: |(1, 2, 2, 4)/5|");
    }

    public static void testMatrices() {
        System.out.println("\n--- Матрицы ---");

        Matrix3 m3 = new Matrix3();
        m3.m[0][0] = 1; m3.m[0][1] = 2; m3.m[0][2] = 3;
        m3.m[1][0] = 4; m3.m[1][1] = 5; m3.m[1][2] = 6;
        m3.m[2][0] = 7; m3.m[2][1] = 8; m3.m[2][2] = 9;

        Matrix3 id3 = Matrix3.identity();

        check(2, m3.add(id3).m[0][0], "Matrix3.add: m[0][0] (1+1)");
        check(5, m3.add(id3).m[1][1], "Matrix3.add: m[1][1] (5+1)");
        check(0, m3.sub(id3).m[0][0], "Matrix3.sub: m[0][0] (1-1)");
        check(4, m3.sub(id3).m[1][1], "Matrix3.sub: m[1][1] (5-1)");

        check(new Vector3(6, 15, 24), m3.mul(new Vector3(1, 1, 1)),
                "Matrix3.mul(Vector3): M * (1, 1, 1)");

        Matrix3 m3mul = m3.mul(id3);
        check(1, m3mul.m[0][0], "Matrix3.mul(Matrix3): M * I [0][0]");
        check(9, m3mul.m[2][2], "Matrix3.mul(Matrix3): M * I [2][2]");

        Matrix3 m3t = m3.transpose();
        check(4, m3t.m[0][1], "Matrix3.transpose: [0][1] == [1][0]");
        check(2, m3t.m[1][0], "Matrix3.transpose: [1][0] == [0][1]");

        Matrix4 m4 = new Matrix4();
        for (int i = 0; i < 4; i++) m4.m[i][i] = 2;
        Matrix4 id4 = Matrix4.identity();

        check(3, m4.add(id4).m[0][0], "Matrix4.add: [0][0] (2+1)");
        check(1, m4.sub(id4).m[0][0], "Matrix4.sub: [0][0] (2-1)");

        check(new Vector4(2, 4, 6, 8), m4.mul(new Vector4(1, 2, 3, 4)),
                "Matrix4.mul(Vector4): M * (1, 2, 3, 4)");

        Matrix4 m4mul = m4.mul(id4);
        check(2, m4mul.m[0][0], "Matrix4.mul(Matrix4): M * I [0][0]");

        check(new Vector4(1, 2, 3, 4), id4.mul(new Vector4(1, 2, 3, 4)),
                "Matrix4.mul: I * (1, 2, 3, 4)");

        Matrix4 m4t = m4.transpose();
        check(2, m4t.m[0][0], "Matrix4.transpose: [0][0]");
        check(0, m4t.m[0][1], "Matrix4.transpose: [0][1]");
    }

    public static void testExceptions() {
        System.out.println("\n--- Ошибки ---");

        try {
            new Vector2(1, 2).div(0);
            System.out.println("[FAIL] Vector2.div(0): исключение не выброшено");
        } catch (ArithmeticException e) {
            System.out.println("[OK]   Vector2.div(0): перехвачено ArithmeticException");
        }

        try {
            new Vector3(1, 2, 3).div(0);
            System.out.println("[FAIL] Vector3.div(0): исключение не выброшено");
        } catch (ArithmeticException e) {
            System.out.println("[OK]   Vector3.div(0): перехвачено ArithmeticException");
        }

        try {
            new Vector4(1, 2, 3, 4).div(0);
            System.out.println("[FAIL] Vector4.div(0): исключение не выброшено");
        } catch (ArithmeticException e) {
            System.out.println("[OK]   Vector4.div(0): перехвачено ArithmeticException");
        }

        try {
            new Vector2(0, 0).normalize();
            System.out.println("[FAIL] Vector2.normalize(0,0): исключение не выброшено");
        } catch (ArithmeticException e) {
            System.out.println("[OK]   Vector2.normalize(0,0): перехвачено ArithmeticException");
        }

        try {
            new Vector3(0, 0, 0).normalize();
            System.out.println("[FAIL] Vector3.normalize(0,0,0): исключение не выброшено");
        } catch (ArithmeticException e) {
            System.out.println("[OK]   Vector3.normalize(0,0,0): перехвачено ArithmeticException");
        }

        try {
            new Vector4(0, 0, 0, 0).normalize();
            System.out.println("[FAIL] Vector4.normalize(0,0,0,0): исключение не выброшено");
        } catch (ArithmeticException e) {
            System.out.println("[OK]   Vector4.normalize(0,0,0,0): перехвачено ArithmeticException");
        }
    }
}