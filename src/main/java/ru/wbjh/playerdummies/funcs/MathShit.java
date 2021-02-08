package ru.wbjh.playerdummies.funcs;

import org.apache.commons.math3.geometry.euclidean.threed.Rotation;
import org.apache.commons.math3.geometry.euclidean.threed.RotationConvention;
import org.apache.commons.math3.geometry.euclidean.threed.RotationOrder;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;

public class MathShit {

    public static double average(double x1, double x2, double value) {
        return x1 + (x2 - x1) * value;
    }

    public static EulerAngle average(EulerAngle angle1, EulerAngle angle2, double value) {
        double x = average(angle1.getX(), angle2.getX(), value);
        double y = average(angle1.getY(), angle2.getY(), value);
        double z = average(angle1.getZ(), angle2.getZ(), value);
        return new EulerAngle(x, y, z);
    }

    public static Vector average(Vector vector1, Vector vector2, double value) {
        double x = average(vector1.getX(), vector2.getX(), value);
        double y = average(vector1.getY(), vector2.getY(), value);
        double z = average(vector1.getZ(), vector2.getZ(), value);
        return new Vector(x, y, z);
    }

    public static EulerAngle sum1(EulerAngle angle1, EulerAngle angle2) {
        double x = angle1.getX() + angle2.getX();
        double y = angle1.getY() + angle2.getY();
        double z = angle1.getZ() + angle2.getZ();
        return new EulerAngle(x, y, z);
    }

    public static double[] polarRotate2D(double x, double y, double rotate) {
        if (rotate % (Math.PI * 2) != 0) {
            double angle = Math.atan2(x, y) - rotate;
            double radius = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
            x = Math.sin(angle) * radius;
            y = Math.cos(angle) * radius;
        }
        return new double[] {x, y};
    }

    public static Vector polarRotate3D(double x, double y, double z, EulerAngle angle) {
        return polarRotate3D(new Vector(x, y, z), angle);
    }

    public static Vector polarRotate3D(Vector vector, EulerAngle angle) {
        double x = vector.getX();
        double y = vector.getY();
        double z = vector.getZ();
        double[] result_rotate;
        // поворачиваем по X
        result_rotate = polarRotate2D(y, z, angle.getX());
        y = result_rotate[0];
        z = result_rotate[1];
        // поворачиваем по Z
        result_rotate = polarRotate2D(x, y, angle.getZ());
        x = result_rotate[0];
        y = result_rotate[1];
        // поворачиваем по Y
        result_rotate = polarRotate2D(x, z, angle.getY());
        x = result_rotate[0];
        z = result_rotate[1];
        return new Vector(x, y, z);
    }

    public static Location getCameraLoc(Location vector, double yaw, double pitch, double radius) {
        double x = Math.sin(Math.toRadians(yaw)) * radius * Math.cos(Math.toRadians(pitch)) + vector.getX();
        double z = Math.cos(Math.toRadians(yaw)) * -radius * Math.cos(Math.toRadians(pitch)) + vector.getZ();
        double y = Math.sin(Math.toRadians(pitch)) * radius + vector.getY();
        return new Location(vector.getWorld(), x, y, z);
    }

    public static double[] convertXZYtoYZY(EulerAngle angle) {
        Rotation rot = new Rotation(RotationOrder.XZY, RotationConvention.VECTOR_OPERATOR, angle.getX() + 0.0001, angle.getZ() + 0.0001, angle.getY() + 0.0001);
        return rot.getAngles(RotationOrder.YZY, RotationConvention.VECTOR_OPERATOR);
    }

    public static EulerAngle convertZXYtoXZY(EulerAngle angle) {
        Rotation rot = new Rotation(RotationOrder.ZXY, RotationConvention.VECTOR_OPERATOR, angle.getZ() + 0.0001, angle.getX() + 0.0001, angle.getY() + 0.0001);
        double[] angles = rot.getAngles(RotationOrder.XZY, RotationConvention.VECTOR_OPERATOR);
        //Bukkit.getLogger().info("1: " + Math.toDegrees(angle.getX()) + " " + Math.toDegrees(angle.getY()) + " " + Math.toDegrees(angle.getZ()));
        //Bukkit.getLogger().info("2: " + Math.toDegrees(angles[0]) + " " + Math.toDegrees(angles[2]) + " " + Math.toDegrees(angles[1]));
        return new EulerAngle(angles[0], angles[2], angles[1]);
    }

    public static EulerAngle sum(EulerAngle angle1, EulerAngle angle2) {
        if (angle1 == null || angle2 == null) return null;
        Rotation rot1 = new Rotation(RotationOrder.XZY, RotationConvention.FRAME_TRANSFORM, angle1.getX() + 0.0001, angle1.getZ() + 0.0001, angle1.getY() + 0.0001);
        Rotation rot2 = new Rotation(RotationOrder.XZY, RotationConvention.FRAME_TRANSFORM, angle2.getX() + 0.0001, angle2.getZ() + 0.0001, angle2.getY() + 0.0001);
        Rotation rot3 = rot2.applyTo(rot1);
        double[] angles3 = rot3.getAngles(RotationOrder.XZY, RotationConvention.FRAME_TRANSFORM);

        double[] angles1 = rot1.getAngles(RotationOrder.XZY, RotationConvention.FRAME_TRANSFORM);
        double[] angles2 = rot2.getAngles(RotationOrder.XZY, RotationConvention.FRAME_TRANSFORM);
        //Bukkit.getLogger().info("1: " + Math.toDegrees(angles1[0]) + " " + Math.toDegrees(angles1[2]) + " " + Math.toDegrees(angles1[1]));
        //Bukkit.getLogger().info("2: " + Math.toDegrees(angles2[0]) + " " + Math.toDegrees(angles2[2]) + " " + Math.toDegrees(angles2[1]));
        //Bukkit.getLogger().info("1: " + Math.toDegrees(angle1.getX()) + " " + Math.toDegrees(angle1.getY()) + " " + Math.toDegrees(angle1.getZ()));
        //Bukkit.getLogger().info("2: " + Math.toDegrees(angle2.getX()) + " " + Math.toDegrees(angle2.getY()) + " " + Math.toDegrees(angle2.getZ()));
        //Bukkit.getLogger().info("3: " + Math.toDegrees(angles3[0]) + " " + Math.toDegrees(angles3[2]) + " " + Math.toDegrees(angles3[1]));
        return new EulerAngle(angles3[0], angles3[2], angles3[1]);
    }
}
