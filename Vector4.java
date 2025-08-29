package geometry3d;

public class Vector4 {
    public double x, y, z, w;

    public Vector4(double x, double y, double z, double w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    // Producto cruz entre dos vectores 4D (se calcula como si fuera 3D)
    public static Vector4 crossProduct(Vector4 v1, Vector4 v2) {
        return new Vector4(
            v1.y * v2.z - v1.z * v2.y,
            v1.z * v2.x - v1.x * v2.z,
            v1.x * v2.y - v1.y * v2.x,
            0 // w se mantiene en 0 para el producto cruz
        );
    }

    // Producto punto entre dos vectores 4D
    public static double dotProduct(Vector4 v1, Vector4 v2) {
        return v1.x * v2.x + v1.y * v2.y + v1.z * v2.z + v1.w * v2.w;
    }

    // Calcular la magnitud del vector
    public double magnitude() {
        return Math.sqrt(x * x + y * y + z * z + w * w);
    }

    // Normalizar el vector
    public void normalize() {
        double mag = magnitude();
        if (mag > 0) {
            x /= mag;
            y /= mag;
            z /= mag;
            w /= mag;
        }
    }
}
