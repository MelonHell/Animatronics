//package ru.wbjh.playerdummies.funcs;
//
//import org.bukkit.Location;
//import org.bukkit.util.EulerAngle;
//
//public class PolarRotate {
////	public static double[] polar_rotate_2d(double pos_x, double pos_y, double rotate) {
////		if (rotate % (Math.PI * 2) != 0) {
////			double angle = Math.atan2(pos_x, pos_y) - rotate;
////			double radius = Math.sqrt(Math.pow(pos_x, 2) + Math.pow(pos_y, 2));
////			pos_x = Math.sin(angle) * radius;
////			pos_y = Math.cos(angle) * radius;
////		}
////		return new double[] {pos_x, pos_y};
////	}
//
////	public static Location polar_rotate_3d(Location loc, EulerAngle angle) {
////
////		double[] result_rotate;
////
////		// поворачиваем по X
////		result_rotate = polar_rotate_2d(loc.getY(), loc.getZ(), angle.getX());
////		loc.setY(result_rotate[0]);
////		loc.setZ(result_rotate[1]);
////
////		// поворачиваем по Z
////		result_rotate = polar_rotate_2d(loc.getX(), loc.getY(), -angle.getZ());
////		loc.setX(result_rotate[0]);
////		loc.setY(result_rotate[1]);
////
////		// поворачиваем по Y
////		result_rotate = polar_rotate_2d(loc.getX(), loc.getZ(), angle.getY());
////		loc.setX(result_rotate[0]);
////		loc.setZ(result_rotate[1]);
////
////
////
////		return loc;
////	}
//
////	public static Location polar_rotate_3d_yaw_pitch(Location loc, double yaw, double pitch, double radius) {
////
////		Location newLoc = new Location(loc.getWorld(), 0, 0, 0);
////
////		newLoc.setX(Math.sin(Math.toRadians(yaw)) * radius * Math.cos(Math.toRadians(pitch)) + loc.getX());
////		newLoc.setZ(Math.cos(Math.toRadians(yaw)) * -radius * Math.cos(Math.toRadians(pitch)) + loc.getZ());
////		newLoc.setY(Math.sin(Math.toRadians(pitch)) * radius + loc.getY());
////
////		return newLoc;
////	}
//
////	public static EulerAngle angleSum(EulerAngle a1, EulerAngle a2) {
////		double x = a1.getX() + a2.getX();
////		double y = a1.getY() + a2.getY();
////		double z = a1.getZ() + a2.getZ();
////		return new EulerAngle(x, y, z);
////	}
//
//}
