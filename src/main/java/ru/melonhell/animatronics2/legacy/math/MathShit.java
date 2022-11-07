package ru.melonhell.animatronics2.legacy.math;

import lombok.experimental.UtilityClass;
import org.apache.commons.geometry.euclidean.threed.rotation.AxisAngleSequence;
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame;
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence;
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.apache.commons.geometry.euclidean.twod.Vector2D;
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
        return Vector2D.of(x, y);
    }

    public Vector polarRotate3D(Vector vector, QuaternionRotation angle) {
        return polarRotate3D(vector.getX(), vector.getY(), vector.getZ(), angle);
    }

    public Vector polarRotate3D(Vector vector, EulerAngle angle) {
        return polarRotate3D(vector.getX(), vector.getY(), vector.getZ(), angle);
    }

    public Vector polarRotate3D(double x, double y, double z, QuaternionRotation rot) {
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
    public EulerAngle toEulerAngle(QuaternionRotation rot) {
        AxisAngleSequence axisAngleSequence = rot.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.XZY);
        return new EulerAngle(axisAngleSequence.getAngle1(), axisAngleSequence.getAngle3(), axisAngleSequence.getAngle2());
    }

    public static QuaternionRotation convertZXYtoRotation(Vector angle) {
        return QuaternionRotation.fromAxisAngleSequence(new AxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.ZXY, angle.getZ(), angle.getX(), angle.getY()));
    }
}
