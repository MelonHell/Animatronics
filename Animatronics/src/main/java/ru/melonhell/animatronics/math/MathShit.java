package ru.melonhell.animatronics.math;

import lombok.experimental.UtilityClass;
import org.apache.commons.math3.geometry.euclidean.threed.RotationConvention;
import org.apache.commons.math3.geometry.euclidean.threed.RotationOrder;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;

@UtilityClass
public class MathShit {

    // найти точку на отрезке от x1 до x2 со значением value
    public double average(double x1, double x2, double value) {
        return x1 + (x2 - x1) * value;
    }

    // то же самое для векторов
    public Vector average(Vector vector1, Vector vector2, double value) {
        double x = average(vector1.getX(), vector2.getX(), value);
        double y = average(vector1.getY(), vector2.getY(), value);
        double z = average(vector1.getZ(), vector2.getZ(), value);
        return new Vector(x, y, z);
    }

    // найти координаты после вращения на rotate градусов
    public Vector2D polarRotate2D(double x, double y, double rotate) {
        if (rotate % (Math.PI * 2) != 0) {
            double angle = Math.atan2(x, y) - rotate;
            double radius = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
            x = Math.sin(angle) * radius;
            y = Math.cos(angle) * radius;
        }
        return new Vector2D(x, y);
    }

    public Vector polarRotate3D(Vector vector, Rotation angle) {
        return polarRotate3D(vector.getX(), vector.getY(), vector.getZ(), angle);
    }

    public Vector polarRotate3D(Vector vector, EulerAngle angle) {
        return polarRotate3D(vector.getX(), vector.getY(), vector.getZ(), angle);
    }

    public Vector polarRotate3D(double x, double y, double z, Rotation rot) {
        EulerAngle angle = toEulerAngle(rot);
        return polarRotate3D(x, y, z, angle);
    }

    public Vector polarRotate3D(double x, double y, double z, EulerAngle angle) {
        Vector2D result_rotate;
        // поворачиваем по X
        result_rotate = polarRotate2D(y, z, angle.getX());
        y = result_rotate.getX();
        z = result_rotate.getY();
        // поворачиваем по Z
        result_rotate = polarRotate2D(x, y, angle.getZ());
        x = result_rotate.getX();
        y = result_rotate.getY();
        // поворачиваем по Y
        result_rotate = polarRotate2D(x, z, angle.getY());
        x = result_rotate.getX();
        z = result_rotate.getY();
        return new Vector(x, y, z);
    }

    // преобразователи разных систем координат
    public EulerAngle toEulerAngle(Rotation rot) {
        double[] angles = rot.getAngles(RotationOrder.XZY);
        return new EulerAngle(angles[0], angles[2], angles[1]);
    }

    public static Rotation convertZXYtoRotation(Vector angle) {
        // хз нахуй эти 0.001, но с ними оно стабильнее, какие-то приколы в Rotation классе
        return new Rotation(RotationOrder.ZXY, RotationConvention.VECTOR_OPERATOR, angle.getZ() + 0.001, angle.getX() + 0.001, angle.getY() + 0.001);
    }
}
