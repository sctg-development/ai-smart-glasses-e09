package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ps5 {
    public static final float a = -4.2f;

    @dza
    public static final dy<Float, sy> createAnimation(@dza os5 os5Var, float f, float f2) {
        return hy.DecayAnimation(os5Var, f, f2);
    }

    public static /* synthetic */ dy createAnimation$default(os5 os5Var, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return createAnimation(os5Var, f, f2);
    }
}
