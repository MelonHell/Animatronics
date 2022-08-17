
package ru.melonhell.animatronics.utils;

import lombok.experimental.UtilityClass;
import org.apache.commons.math3.geometry.euclidean.threed.Rotation;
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

    // то же самое для углов
    public EulerAngle average(EulerAngle angle1, EulerAngle angle2, double value) {
        double x = average(angle1.getX(), angle2.getX(), value);
        double y = average(angle1.getY(), angle2.getY(), value);
        double z = average(angle1.getZ(), angle2.getZ(), value);
        return new EulerAngle(x, y, z);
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
        EulerAngle angle = convertRotationToXZY(rot);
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

    public Location getCameraLoc(Location vector, double yaw, double pitch, double radius) {
        double x = Math.sin(Math.toRadians(yaw)) * radius * Math.cos(Math.toRadians(pitch)) + vector.getX();
        double z = Math.cos(Math.toRadians(yaw)) * -radius * Math.cos(Math.toRadians(pitch)) + vector.getZ();
        double y = Math.sin(Math.toRadians(pitch)) * radius + vector.getY();
        return new Location(vector.getWorld(), x, y, z);
    }

    // преобразователи разных систем координат
    public double[] convertXZYtoYZY(EulerAngle angle) {
        Rotation rot = new Rotation(RotationOrder.XZY, RotationConvention.VECTOR_OPERATOR, angle.getX() + 0.0001, angle.getZ() + 0.0001, angle.getY() + 0.0001);
        return rot.getAngles(RotationOrder.YZY, RotationConvention.VECTOR_OPERATOR);
    }

    public EulerAngle convertZXYtoXZY(EulerAngle angle) {
        Rotation rot = new Rotation(RotationOrder.ZXY, RotationConvention.VECTOR_OPERATOR, angle.getZ() + 0.0001, angle.getX() + 0.0001, angle.getY() + 0.0001);
        double[] angles = rot.getAngles(RotationOrder.XZY, RotationConvention.VECTOR_OPERATOR);
        return new EulerAngle(angles[0], angles[2], angles[1]);
    }

    // повернуть хуйню сначала на angle1 а потом на angle2, крч, если просто сложить углы, будет хуйня. надо сначала повернуть, а потом повернуть ещё раз, это крч разные вещи, так надо
    public EulerAngle sum(EulerAngle angle1, EulerAngle angle2) {
        if (angle1 == null || angle2 == null) return null;
        Rotation rot1 = new Rotation(RotationOrder.XZY, RotationConvention.FRAME_TRANSFORM, angle1.getX() + 0.0001, angle1.getZ() + 0.0001, angle1.getY() + 0.0001);
        Rotation rot2 = new Rotation(RotationOrder.XZY, RotationConvention.FRAME_TRANSFORM, angle2.getX() + 0.0001, angle2.getZ() + 0.0001, angle2.getY() + 0.0001);
        Rotation rot3 = rot2.applyTo(rot1);
        double[] angles = rot3.getAngles(RotationOrder.XZY, RotationConvention.FRAME_TRANSFORM);
        return new EulerAngle(angles[0], angles[2], angles[1]);
    }

    public EulerAngle convertRotationToXZY(Rotation rot) {
        double[] angles = TestMathShit.getAngles(rot, RotationOrder.XZY);
        return new EulerAngle(angles[0], angles[2], angles[1]);
    }

    public double[] convertRotationToYZY(Rotation angle) {
        return TestMathShit.getAngles(angle, RotationOrder.YZY);
    }

    public static Rotation convertZXYtoRotation(EulerAngle angle) {
        return new Rotation(RotationOrder.ZXY, RotationConvention.VECTOR_OPERATOR, angle.getZ() + 0.001D, angle.getX() + 0.001D, angle.getY() + 0.001D);
    }
}
