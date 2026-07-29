package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class ok3 {

    @dza
    public static final Object a;

    static {
        lpd.a aVar = lpd.b;
        a = lpd.m3125constructorimpl(w08.getCOROUTINE_SUSPENDED());
    }

    @noh(markerClass = {l65.class})
    @nxe(version = "1.7")
    public static final <T, R> R invoke(@dza nk3<T, R> nk3Var, T t) {
        t08.checkNotNullParameter(nk3Var, "<this>");
        return (R) new qk3(nk3Var.getBlock$kotlin_stdlib(), t).runCallLoop();
    }
}
