package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xw {

    @dza
    public static final sy a = xy.AnimationVector(Float.POSITIVE_INFINITY);

    @dza
    public static final ty b = xy.AnimationVector(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    @dza
    public static final uy c = xy.AnimationVector(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    @dza
    public static final vy d = xy.AnimationVector(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    @dza
    public static final sy e = xy.AnimationVector(Float.NEGATIVE_INFINITY);

    @dza
    public static final ty f = xy.AnimationVector(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    @dza
    public static final uy g = xy.AnimationVector(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    @dza
    public static final vy h = xy.AnimationVector(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    @dza
    public static final qw<Float, sy> Animatable(float f2, float f3) {
        return new qw<>(Float.valueOf(f2), ibh.getVectorConverter(ns5.a), Float.valueOf(f3), null, 8, null);
    }

    public static /* synthetic */ qw Animatable$default(float f2, float f3, int i, Object obj) {
        if ((i & 2) != 0) {
            f3 = 0.01f;
        }
        return Animatable(f2, f3);
    }
}
