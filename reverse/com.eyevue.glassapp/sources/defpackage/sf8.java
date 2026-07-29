package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class sf8 {
    public static final float a = 100.0f;
    public static taf<WeakReference<Interpolator>> c;
    public static final Interpolator b = new LinearInterpolator();
    public static r98.a d = r98.a.of("t", w32.h, "e", "o", "i", w32.g, "to", "ti");
    public static r98.a e = r98.a.of("x", "y");

    public static <T> pf8<T> a(r98 r98Var, s99 s99Var, float f, vah<T> vahVar, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return parseMultiDimensionalKeyframe(s99Var, r98Var, f, vahVar);
        }
        return z ? parseKeyframe(s99Var, r98Var, f, vahVar) : parseStaticValue(r98Var, f, vahVar);
    }

    @l1b
    private static WeakReference<Interpolator> getInterpolator(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (sf8.class) {
            weakReference = pathInterpolatorCache().get(i);
        }
        return weakReference;
    }

    private static Interpolator interpolatorFor(PointF pointF, PointF pointF2) {
        Interpolator interpolatorCreate;
        pointF.x = pfa.clamp(pointF.x, -1.0f, 1.0f);
        pointF.y = pfa.clamp(pointF.y, -100.0f, 100.0f);
        pointF2.x = pfa.clamp(pointF2.x, -1.0f, 1.0f);
        float fClamp = pfa.clamp(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fClamp;
        int iHashFor = h9h.hashFor(pointF.x, pointF.y, pointF2.x, fClamp);
        WeakReference<Interpolator> interpolator = getInterpolator(iHashFor);
        Interpolator interpolator2 = interpolator != null ? interpolator.get() : null;
        if (interpolator == null || interpolator2 == null) {
            try {
                interpolatorCreate = h2c.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e2) {
                interpolatorCreate = "The Path cannot loop back on itself.".equals(e2.getMessage()) ? h2c.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
            }
            interpolator2 = interpolatorCreate;
            try {
                putInterpolator(iHashFor, new WeakReference(interpolator2));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolator2;
    }

    private static <T> pf8<T> parseKeyframe(s99 s99Var, r98 r98Var, float f, vah<T> vahVar) throws IOException {
        Interpolator interpolatorInterpolatorFor;
        T t;
        r98Var.beginObject();
        PointF pointFB = null;
        T t2 = null;
        T t3 = null;
        PointF pointFB2 = null;
        PointF pointFB3 = null;
        float fNextDouble = 0.0f;
        boolean z = false;
        PointF pointFB4 = null;
        while (r98Var.hasNext()) {
            switch (r98Var.selectName(d)) {
                case 0:
                    fNextDouble = (float) r98Var.nextDouble();
                    break;
                case 1:
                    t3 = vahVar.parse(r98Var, f);
                    break;
                case 2:
                    t2 = vahVar.parse(r98Var, f);
                    break;
                case 3:
                    pointFB = ha8.b(r98Var, 1.0f);
                    break;
                case 4:
                    pointFB4 = ha8.b(r98Var, 1.0f);
                    break;
                case 5:
                    z = r98Var.nextInt() == 1;
                    break;
                case 6:
                    pointFB2 = ha8.b(r98Var, f);
                    break;
                case 7:
                    pointFB3 = ha8.b(r98Var, f);
                    break;
                default:
                    r98Var.skipValue();
                    break;
            }
        }
        r98Var.endObject();
        if (z) {
            interpolatorInterpolatorFor = b;
            t = t3;
        } else {
            interpolatorInterpolatorFor = (pointFB == null || pointFB4 == null) ? b : interpolatorFor(pointFB, pointFB4);
            t = t2;
        }
        pf8<T> pf8Var = new pf8<>(s99Var, t3, t, interpolatorInterpolatorFor, fNextDouble, null);
        pf8Var.o = pointFB2;
        pf8Var.p = pointFB3;
        return pf8Var;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01ea  */
    private static <T> pf8<T> parseMultiDimensionalKeyframe(s99 s99Var, r98 r98Var, float f, vah<T> vahVar) throws IOException {
        Interpolator interpolatorInterpolatorFor;
        Interpolator interpolatorInterpolatorFor2;
        Interpolator interpolatorInterpolatorFor3;
        T t;
        pf8<T> pf8Var;
        PointF pointF;
        float f2;
        PointF pointF2;
        r98Var.beginObject();
        PointF pointFB = null;
        boolean z = false;
        PointF pointFB2 = null;
        PointF pointFB3 = null;
        PointF pointF3 = null;
        T t2 = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        float fNextDouble = 0.0f;
        PointF pointFB4 = null;
        T t3 = null;
        while (r98Var.hasNext()) {
            switch (r98Var.selectName(d)) {
                case 0:
                    pointF = pointFB;
                    fNextDouble = (float) r98Var.nextDouble();
                    pointFB = pointF;
                    break;
                case 1:
                    pointF = pointFB;
                    t2 = vahVar.parse(r98Var, f);
                    pointFB = pointF;
                    break;
                case 2:
                    pointF = pointFB;
                    t3 = vahVar.parse(r98Var, f);
                    pointFB = pointF;
                    break;
                case 3:
                    pointF = pointFB;
                    f2 = fNextDouble;
                    PointF pointF7 = pointFB4;
                    if (r98Var.peek() == r98.b.BEGIN_OBJECT) {
                        r98Var.beginObject();
                        float fNextDouble2 = 0.0f;
                        float fNextDouble3 = 0.0f;
                        float fNextDouble4 = 0.0f;
                        float fNextDouble5 = 0.0f;
                        while (r98Var.hasNext()) {
                            int iSelectName = r98Var.selectName(e);
                            if (iSelectName == 0) {
                                r98.b bVarPeek = r98Var.peek();
                                r98.b bVar = r98.b.NUMBER;
                                if (bVarPeek == bVar) {
                                    fNextDouble4 = (float) r98Var.nextDouble();
                                    fNextDouble2 = fNextDouble4;
                                } else {
                                    r98Var.beginArray();
                                    fNextDouble2 = (float) r98Var.nextDouble();
                                    fNextDouble4 = r98Var.peek() == bVar ? (float) r98Var.nextDouble() : fNextDouble2;
                                    r98Var.endArray();
                                }
                            } else if (iSelectName != 1) {
                                r98Var.skipValue();
                            } else {
                                r98.b bVarPeek2 = r98Var.peek();
                                r98.b bVar2 = r98.b.NUMBER;
                                if (bVarPeek2 == bVar2) {
                                    fNextDouble5 = (float) r98Var.nextDouble();
                                    fNextDouble3 = fNextDouble5;
                                } else {
                                    r98Var.beginArray();
                                    fNextDouble3 = (float) r98Var.nextDouble();
                                    fNextDouble5 = r98Var.peek() == bVar2 ? (float) r98Var.nextDouble() : fNextDouble3;
                                    r98Var.endArray();
                                }
                            }
                        }
                        PointF pointF8 = new PointF(fNextDouble2, fNextDouble3);
                        PointF pointF9 = new PointF(fNextDouble4, fNextDouble5);
                        r98Var.endObject();
                        pointF4 = pointF9;
                        pointF3 = pointF8;
                        pointFB4 = pointF7;
                        fNextDouble = f2;
                    } else {
                        pointFB2 = ha8.b(r98Var, f);
                        fNextDouble = f2;
                        pointFB4 = pointF7;
                    }
                    pointFB = pointF;
                    break;
                case 4:
                    if (r98Var.peek() == r98.b.BEGIN_OBJECT) {
                        r98Var.beginObject();
                        float fNextDouble6 = 0.0f;
                        float f3 = 0.0f;
                        float fNextDouble7 = 0.0f;
                        float fNextDouble8 = 0.0f;
                        while (r98Var.hasNext()) {
                            pointFB4 = pointFB4;
                            int iSelectName2 = r98Var.selectName(e);
                            if (iSelectName2 != 0) {
                                pointF2 = pointFB;
                                if (iSelectName2 != 1) {
                                    r98Var.skipValue();
                                } else {
                                    r98.b bVarPeek3 = r98Var.peek();
                                    r98.b bVar3 = r98.b.NUMBER;
                                    if (bVarPeek3 == bVar3) {
                                        fNextDouble8 = (float) r98Var.nextDouble();
                                        fNextDouble = fNextDouble;
                                        f3 = fNextDouble8;
                                    } else {
                                        float f4 = fNextDouble;
                                        r98Var.beginArray();
                                        float fNextDouble9 = (float) r98Var.nextDouble();
                                        float fNextDouble10 = r98Var.peek() == bVar3 ? (float) r98Var.nextDouble() : fNextDouble9;
                                        r98Var.endArray();
                                        fNextDouble = f4;
                                        pointFB = pointF2;
                                        fNextDouble8 = fNextDouble10;
                                        f3 = fNextDouble9;
                                    }
                                }
                            } else {
                                pointF2 = pointFB;
                                float f5 = fNextDouble;
                                r98.b bVarPeek4 = r98Var.peek();
                                r98.b bVar4 = r98.b.NUMBER;
                                if (bVarPeek4 == bVar4) {
                                    fNextDouble7 = (float) r98Var.nextDouble();
                                    fNextDouble = f5;
                                    fNextDouble6 = fNextDouble7;
                                } else {
                                    r98Var.beginArray();
                                    fNextDouble6 = (float) r98Var.nextDouble();
                                    fNextDouble7 = r98Var.peek() == bVar4 ? (float) r98Var.nextDouble() : fNextDouble6;
                                    r98Var.endArray();
                                    fNextDouble = f5;
                                }
                            }
                            pointFB = pointF2;
                        }
                        pointF = pointFB;
                        f2 = fNextDouble;
                        PointF pointF10 = new PointF(fNextDouble6, f3);
                        PointF pointF11 = new PointF(fNextDouble7, fNextDouble8);
                        r98Var.endObject();
                        pointF6 = pointF11;
                        pointF5 = pointF10;
                        fNextDouble = f2;
                    } else {
                        pointF = pointFB;
                        pointFB3 = ha8.b(r98Var, f);
                    }
                    pointFB = pointF;
                    break;
                case 5:
                    z = r98Var.nextInt() == 1;
                    break;
                case 6:
                    pointFB4 = ha8.b(r98Var, f);
                    break;
                case 7:
                    pointFB = ha8.b(r98Var, f);
                    break;
                default:
                    r98Var.skipValue();
                    break;
            }
        }
        PointF pointF12 = pointFB;
        float f6 = fNextDouble;
        PointF pointF13 = pointFB4;
        r98Var.endObject();
        if (z) {
            interpolatorInterpolatorFor = b;
            t = t2;
        } else {
            if (pointFB2 == null || pointFB3 == null) {
                if (pointF3 == null || pointF4 == null || pointF5 == null || pointF6 == null) {
                    interpolatorInterpolatorFor = b;
                } else {
                    interpolatorInterpolatorFor2 = interpolatorFor(pointF3, pointF5);
                    interpolatorInterpolatorFor3 = interpolatorFor(pointF4, pointF6);
                    t = t3;
                    interpolatorInterpolatorFor = null;
                }
                if (interpolatorInterpolatorFor2 != null || interpolatorInterpolatorFor3 == null) {
                    pf8Var = new pf8<>(s99Var, t2, t, interpolatorInterpolatorFor, f6, null);
                } else {
                    pf8Var = new pf8<>(s99Var, t2, t, interpolatorInterpolatorFor2, interpolatorInterpolatorFor3, f6, null);
                }
                pf8Var.o = pointF13;
                pf8Var.p = pointF12;
                return pf8Var;
            }
            interpolatorInterpolatorFor = interpolatorFor(pointFB2, pointFB3);
            t = t3;
        }
        interpolatorInterpolatorFor2 = null;
        interpolatorInterpolatorFor3 = null;
        if (interpolatorInterpolatorFor2 != null) {
            pf8Var = new pf8<>(s99Var, t2, t, interpolatorInterpolatorFor, f6, null);
        } else {
            pf8Var = new pf8<>(s99Var, t2, t, interpolatorInterpolatorFor, f6, null);
        }
        pf8Var.o = pointF13;
        pf8Var.p = pointF12;
        return pf8Var;
    }

    private static <T> pf8<T> parseStaticValue(r98 r98Var, float f, vah<T> vahVar) throws IOException {
        return new pf8<>(vahVar.parse(r98Var, f));
    }

    private static taf<WeakReference<Interpolator>> pathInterpolatorCache() {
        if (c == null) {
            c = new taf<>();
        }
        return c;
    }

    private static void putInterpolator(int i, WeakReference<Interpolator> weakReference) {
        synchronized (sf8.class) {
            c.put(i, weakReference);
        }
    }
}
