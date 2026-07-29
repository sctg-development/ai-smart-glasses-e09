package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f2c {

    @dza
    public static final w1c a = hu.Path();

    @dza
    public static final e2c PathHitTester(@dza w1c w1cVar, @it5(from = 0.0d) float f) {
        e2c e2cVar = new e2c();
        e2cVar.updatePath(w1cVar, f);
        return e2cVar;
    }

    public static /* synthetic */ e2c PathHitTester$default(w1c w1cVar, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.5f;
        }
        return PathHitTester(w1cVar, f);
    }
}
