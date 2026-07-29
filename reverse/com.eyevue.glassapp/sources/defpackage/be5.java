package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class be5 {
    public static final float a = 0.5f;

    private be5() {
    }

    public static void a(@it5(from = 0.0d, to = 1.0d) float f, float[] fArr) {
        if (f <= 0.5f) {
            fArr[0] = 1.0f - (f * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f * 2.0f) - 1.0f;
        }
    }
}
