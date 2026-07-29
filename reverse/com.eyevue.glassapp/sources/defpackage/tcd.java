package defpackage;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rect.kt\nandroidx/core/graphics/RectKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,365:1\n344#1,3:366\n344#1,3:369\n257#1,6:372\n122#1,3:378\n132#1,3:381\n344#1,3:384\n344#1,3:387\n344#1,3:390\n1#2:393\n*S KotlinDebug\n*F\n+ 1 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n191#1:366,3\n192#1:369,3\n251#1:372,6\n268#1:378,3\n273#1:381,3\n313#1:384,3\n314#1:387,3\n358#1:390,3\n*E\n"})
public final class tcd {
    @dza
    @nrf({"CheckResult"})
    public static final Rect and(@dza Rect rect, @dza Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        return rect3;
    }

    public static final int component1(@dza Rect rect) {
        return rect.left;
    }

    public static final int component2(@dza Rect rect) {
        return rect.top;
    }

    public static final int component3(@dza Rect rect) {
        return rect.right;
    }

    public static final int component4(@dza Rect rect) {
        return rect.bottom;
    }

    public static final boolean contains(@dza Rect rect, @dza Point point) {
        return rect.contains(point.x, point.y);
    }

    @dza
    public static final Region minus(@dza Rect rect, @dza Rect rect2) {
        Region region = new Region(rect);
        region.op(rect2, Region.Op.DIFFERENCE);
        return region;
    }

    @dza
    public static final Rect or(@dza Rect rect, @dza Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.union(rect2);
        return rect3;
    }

    @dza
    public static final Rect plus(@dza Rect rect, @dza Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.union(rect2);
        return rect3;
    }

    @dza
    public static final Rect times(@dza Rect rect, int i) {
        Rect rect2 = new Rect(rect);
        rect2.top *= i;
        rect2.left *= i;
        rect2.right *= i;
        rect2.bottom *= i;
        return rect2;
    }

    @dza
    public static final Rect toRect(@dza RectF rectF) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        return rect;
    }

    @dza
    public static final RectF toRectF(@dza Rect rect) {
        return new RectF(rect);
    }

    @dza
    public static final Region toRegion(@dza Rect rect) {
        return new Region(rect);
    }

    @dza
    public static final RectF transform(@dza RectF rectF, @dza Matrix matrix) {
        matrix.mapRect(rectF);
        return rectF;
    }

    @dza
    public static final Region xor(@dza Rect rect, @dza Rect rect2) {
        Region region = new Region(rect);
        region.op(rect2, Region.Op.XOR);
        return region;
    }

    public static final float component1(@dza RectF rectF) {
        return rectF.left;
    }

    public static final float component2(@dza RectF rectF) {
        return rectF.top;
    }

    public static final float component3(@dza RectF rectF) {
        return rectF.right;
    }

    public static final float component4(@dza RectF rectF) {
        return rectF.bottom;
    }

    public static final boolean contains(@dza RectF rectF, @dza PointF pointF) {
        return rectF.contains(pointF.x, pointF.y);
    }

    @dza
    public static final Region toRegion(@dza RectF rectF) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        return new Region(rect);
    }

    @dza
    @nrf({"CheckResult"})
    public static final RectF and(@dza RectF rectF, @dza RectF rectF2) {
        RectF rectF3 = new RectF(rectF);
        rectF3.intersect(rectF2);
        return rectF3;
    }

    @dza
    public static final Region minus(@dza RectF rectF, @dza RectF rectF2) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        Region region = new Region(rect);
        Rect rect2 = new Rect();
        rectF2.roundOut(rect2);
        region.op(rect2, Region.Op.DIFFERENCE);
        return region;
    }

    @dza
    public static final RectF or(@dza RectF rectF, @dza RectF rectF2) {
        RectF rectF3 = new RectF(rectF);
        rectF3.union(rectF2);
        return rectF3;
    }

    @dza
    public static final RectF plus(@dza RectF rectF, @dza RectF rectF2) {
        RectF rectF3 = new RectF(rectF);
        rectF3.union(rectF2);
        return rectF3;
    }

    @dza
    public static final Region xor(@dza RectF rectF, @dza RectF rectF2) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        Region region = new Region(rect);
        Rect rect2 = new Rect();
        rectF2.roundOut(rect2);
        region.op(rect2, Region.Op.XOR);
        return region;
    }

    @dza
    public static final Rect plus(@dza Rect rect, int i) {
        Rect rect2 = new Rect(rect);
        rect2.offset(i, i);
        return rect2;
    }

    @dza
    public static final RectF times(@dza RectF rectF, float f) {
        RectF rectF2 = new RectF(rectF);
        rectF2.top *= f;
        rectF2.left *= f;
        rectF2.right *= f;
        rectF2.bottom *= f;
        return rectF2;
    }

    @dza
    public static final RectF plus(@dza RectF rectF, float f) {
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(f, f);
        return rectF2;
    }

    @dza
    public static final Rect plus(@dza Rect rect, @dza Point point) {
        Rect rect2 = new Rect(rect);
        rect2.offset(point.x, point.y);
        return rect2;
    }

    @dza
    public static final Rect minus(@dza Rect rect, int i) {
        Rect rect2 = new Rect(rect);
        int i2 = -i;
        rect2.offset(i2, i2);
        return rect2;
    }

    @dza
    public static final RectF plus(@dza RectF rectF, @dza PointF pointF) {
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(pointF.x, pointF.y);
        return rectF2;
    }

    @dza
    public static final RectF times(@dza RectF rectF, int i) {
        float f = i;
        RectF rectF2 = new RectF(rectF);
        rectF2.top *= f;
        rectF2.left *= f;
        rectF2.right *= f;
        rectF2.bottom *= f;
        return rectF2;
    }

    @dza
    public static final RectF minus(@dza RectF rectF, float f) {
        RectF rectF2 = new RectF(rectF);
        float f2 = -f;
        rectF2.offset(f2, f2);
        return rectF2;
    }

    @dza
    public static final Rect minus(@dza Rect rect, @dza Point point) {
        Rect rect2 = new Rect(rect);
        rect2.offset(-point.x, -point.y);
        return rect2;
    }

    @dza
    public static final RectF minus(@dza RectF rectF, @dza PointF pointF) {
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(-pointF.x, -pointF.y);
        return rectF2;
    }
}
