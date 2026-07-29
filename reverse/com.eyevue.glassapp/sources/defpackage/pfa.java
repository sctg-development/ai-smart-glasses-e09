package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class pfa {
    public static final PointF a = new PointF();

    public static int a(float f, float f2) {
        return floorMod((int) f, (int) f2);
    }

    public static PointF addPoints(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static int clamp(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static boolean contains(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    private static int floorDiv(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    private static int floorMod(int i, int i2) {
        return i - (i2 * floorDiv(i, i2));
    }

    public static void getPathFromData(qpe qpeVar, Path path) {
        path.reset();
        PointF initialPoint = qpeVar.getInitialPoint();
        path.moveTo(initialPoint.x, initialPoint.y);
        a.set(initialPoint.x, initialPoint.y);
        for (int i = 0; i < qpeVar.getCurves().size(); i++) {
            c93 c93Var = qpeVar.getCurves().get(i);
            PointF controlPoint1 = c93Var.getControlPoint1();
            PointF controlPoint2 = c93Var.getControlPoint2();
            PointF vertex = c93Var.getVertex();
            PointF pointF = a;
            if (controlPoint1.equals(pointF) && controlPoint2.equals(vertex)) {
                path.lineTo(vertex.x, vertex.y);
            } else {
                path.cubicTo(controlPoint1.x, controlPoint1.y, controlPoint2.x, controlPoint2.y, vertex.x, vertex.y);
            }
            pointF.set(vertex.x, vertex.y);
        }
        if (qpeVar.isClosed()) {
            path.close();
        }
    }

    public static float lerp(float f, float f2, @it5(from = 0.0d, to = 1.0d) float f3) {
        return f + (f3 * (f2 - f));
    }

    public static void resolveKeyPath(ne8 ne8Var, int i, List<ne8> list, ne8 ne8Var2, pe8 pe8Var) {
        if (ne8Var.fullyResolvesTo(pe8Var.getName(), i)) {
            list.add(ne8Var2.addKey(pe8Var.getName()).resolve(pe8Var));
        }
    }

    public static float clamp(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static double lerp(double d, double d2, @it5(from = 0.0d, to = 1.0d) double d3) {
        return d + (d3 * (d2 - d));
    }

    public static double clamp(double d, double d2, double d3) {
        return Math.max(d2, Math.min(d3, d));
    }

    public static int lerp(int i, int i2, @it5(from = 0.0d, to = 1.0d) float f) {
        return (int) (i + (f * (i2 - i)));
    }
}
