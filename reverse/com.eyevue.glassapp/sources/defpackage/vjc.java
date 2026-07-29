package defpackage;

import android.graphics.Point;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class vjc {
    public static final int component1(@dza Point point) {
        return point.x;
    }

    public static final int component2(@dza Point point) {
        return point.y;
    }

    @dza
    public static final Point div(@dza Point point, float f) {
        return new Point(Math.round(point.x / f), Math.round(point.y / f));
    }

    @dza
    public static final Point minus(@dza Point point, @dza Point point2) {
        Point point3 = new Point(point.x, point.y);
        point3.offset(-point2.x, -point2.y);
        return point3;
    }

    @dza
    public static final Point plus(@dza Point point, @dza Point point2) {
        Point point3 = new Point(point.x, point.y);
        point3.offset(point2.x, point2.y);
        return point3;
    }

    @dza
    public static final Point times(@dza Point point, float f) {
        return new Point(Math.round(point.x * f), Math.round(point.y * f));
    }

    @dza
    public static final Point toPoint(@dza PointF pointF) {
        return new Point((int) pointF.x, (int) pointF.y);
    }

    @dza
    public static final PointF toPointF(@dza Point point) {
        return new PointF(point);
    }

    @dza
    public static final Point unaryMinus(@dza Point point) {
        return new Point(-point.x, -point.y);
    }

    public static final float component1(@dza PointF pointF) {
        return pointF.x;
    }

    public static final float component2(@dza PointF pointF) {
        return pointF.y;
    }

    @dza
    public static final PointF div(@dza PointF pointF, float f) {
        return new PointF(pointF.x / f, pointF.y / f);
    }

    @dza
    public static final PointF times(@dza PointF pointF, float f) {
        return new PointF(pointF.x * f, pointF.y * f);
    }

    @dza
    public static final PointF unaryMinus(@dza PointF pointF) {
        return new PointF(-pointF.x, -pointF.y);
    }

    @dza
    public static final PointF minus(@dza PointF pointF, @dza PointF pointF2) {
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(-pointF2.x, -pointF2.y);
        return pointF3;
    }

    @dza
    public static final PointF plus(@dza PointF pointF, @dza PointF pointF2) {
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(pointF2.x, pointF2.y);
        return pointF3;
    }

    @dza
    public static final Point minus(@dza Point point, int i) {
        Point point2 = new Point(point.x, point.y);
        int i2 = -i;
        point2.offset(i2, i2);
        return point2;
    }

    @dza
    public static final Point plus(@dza Point point, int i) {
        Point point2 = new Point(point.x, point.y);
        point2.offset(i, i);
        return point2;
    }

    @dza
    public static final PointF minus(@dza PointF pointF, float f) {
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        float f2 = -f;
        pointF2.offset(f2, f2);
        return pointF2;
    }

    @dza
    public static final PointF plus(@dza PointF pointF, float f) {
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        pointF2.offset(f, f);
        return pointF2;
    }
}
