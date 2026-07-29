package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class a1f implements w42 {

    @dza
    public static final a1f b = new a1f();
    public static final int c = 10;
    public static final int d = 13;
    public static final int e = 32;
    public static final int f = 65279;
    public static final int g = 0;

    private a1f() {
    }

    @dza
    public String toString() {
        return "SingleLineCodepointTransformation";
    }

    @Override // defpackage.w42
    public int transform(int i, int i2) {
        if (i2 == 10) {
            return 32;
        }
        return i2 == 13 ? f : i2;
    }
}
