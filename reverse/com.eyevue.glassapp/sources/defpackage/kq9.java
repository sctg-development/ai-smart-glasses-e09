package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@fpd({fpd.a.LIBRARY})
public final class kq9 {

    @dza
    public static final kq9 a = new kq9();
    public static final int b = 0;

    private kq9() {
    }

    public final float constrainedMap(float f, float f2, float f3, float f4, float f5) {
        return lerp(f, f2, Math.max(0.0f, Math.min(1.0f, lerpInv(f3, f4, f5))));
    }

    public final float lerp(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    public final float lerpInv(float f, float f2, float f3) {
        if (f == f2) {
            return 0.0f;
        }
        return (f3 - f) / (f2 - f);
    }
}
