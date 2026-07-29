package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class es5 {
    public static final float a = 9.80665f;
    public static final float b = 39.37f;
    public static final float c = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: Access modifiers changed from: private */
    public static final float computeDeceleration(float f, float f2) {
        return f2 * 386.0878f * 160.0f * f;
    }
}
