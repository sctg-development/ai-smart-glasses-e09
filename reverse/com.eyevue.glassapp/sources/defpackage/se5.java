package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nFastServiceLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastServiceLoader.kt\nkotlinx/coroutines/internal/FastServiceLoaderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1#2:170\n*E\n"})
public final class se5 {
    public static final boolean a = false;

    static {
        Object objM3125constructorimpl;
        try {
            lpd.a aVar = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        lpd.m3132isSuccessimpl(objM3125constructorimpl);
    }

    public static final boolean getANDROID_DETECTED() {
        return true;
    }
}
