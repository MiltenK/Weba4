package ru.itmo.web;
public final class AreaChecker {
    private AreaChecker() {}
    public static boolean isAllowedRadius(double r) {
        return r == 1 || r == 1.5 || r == 2 || r == 2.5 || r == 3;
    }
    public static boolean isValid(double x, double y, double r, boolean graph) {
        return Double.isFinite(x) && Double.isFinite(y) && y > -5 && y < 5
            && isAllowedRadius(r) && (graph ? x > -5 && x < 5 : x >= -3 && x <= 5 && x == Math.rint(x));
    }
    public static boolean isHit(double x, double y, double r) {
        return (x <= 0 && y >= 0 && y <= 2*x+r)
            || (x <= 0 && y <= 0 && x*x+y*y <= r*r)
            || (x >= 0 && x <= r && y <= 0 && y >= -r);
    }
}
//