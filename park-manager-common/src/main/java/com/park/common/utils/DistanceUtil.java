package com.park.common.utils;

import java.util.HashMap;
import java.util.Map;

import org.gavaghan.geodesy.Ellipsoid;
import org.gavaghan.geodesy.GeodeticCalculator;
import org.gavaghan.geodesy.GeodeticCurve;
import org.gavaghan.geodesy.GlobalCoordinates;

/*
 * @Description:距离工具类
 * @Date:  2022/1/19 - 17:54
 * @Author: park
 */
public class DistanceUtil {
    /**
     * 计算两点之间距离
     */
    public static double computeDistance(double latitude1, double longitude1, double latitude2, double longitude2) {
        GlobalCoordinates source = new GlobalCoordinates(latitude1, longitude1);
        GlobalCoordinates target = new GlobalCoordinates(latitude2, longitude2);
        //创建GeodeticCalculator，调用计算方法，传入坐标系、经纬度用于计算距离
        GeodeticCurve geoCurve = new GeodeticCalculator().calculateGeodeticCurve(Ellipsoid.Sphere, source, target);
        return geoCurve.getEllipsoidalDistance();
    }

    /**
     * 根据输入的地点坐标计算中心点
     *
     * @param str 118.778076,30.905645;118.780764,30.914549
     * @return
     */
    public static Map<String, Double> getCenterPoint(String str) {
        String[] arr = str.split(";");
        int total = arr.length;
        double X = 0, Y = 0, Z = 0;
        for (int i = 0; i < arr.length; i++) {
            double lat, lon, x, y, z;
            lon = Double.parseDouble(arr[i].split(",")[0]) * Math.PI / 180;
            lat = Double.parseDouble(arr[i].split(",")[1]) * Math.PI / 180;
            x = Math.cos(lat) * Math.cos(lon);
            y = Math.cos(lat) * Math.sin(lon);
            z = Math.sin(lat);
            X += x;
            Y += y;
            Z += z;
        }

        X = X / total;
        Y = Y / total;
        Z = Z / total;
        double Lon = Math.atan2(Y, X);
        double Hyp = Math.sqrt(X * X + Y * Y);
        double Lat = Math.atan2(Z, Hyp);

        Map<String, Double> map = new HashMap<String, Double>();
        map.put("lng", Lon * 180 / Math.PI);
        map.put("lat", Lat * 180 / Math.PI);
        return map;
    }

    public static void main(String[] args) {
//        String lng_lat =
//            "118.778076,30.905645;118.780764,30.914549;118.782928,30.9186;118.785621,30.92202;118.790005,30.919169;118.790796,30.917311;118.791029,"
//                + "30.915204;118.791137,30.914693;118.790436,30.905754;118.790005,30.904762;118.786663,30.901354;118.781543,30.903151;";
        String lng_lat ="118.778076,30.905645;118.878076,30.905645";

        Map<String, Double> map = getCenterPoint(lng_lat);
        System.out.println(map.get("lng") + "," + map.get("lat"));//30.589848801178064,118.65923827037791

    }
}
