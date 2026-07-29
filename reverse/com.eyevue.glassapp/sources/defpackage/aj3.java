package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDebugStrings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugStrings.kt\nkotlinx/coroutines/DebugStringsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1#2:19\n*E\n"})
public final class aj3 {
    @dza
    public static final String getClassSimpleName(@dza Object obj) {
        return obj.getClass().getSimpleName();
    }

    @dza
    public static final String getHexAddress(@dza Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    @dza
    public static final String toDebugString(@dza uy2<?> uy2Var) {
        Object objM3125constructorimpl;
        if (uy2Var instanceof y74) {
            return ((y74) uy2Var).toString();
        }
        try {
            lpd.a aVar = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(uy2Var + '@' + getHexAddress(uy2Var));
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        if (lpd.m3128exceptionOrNullimpl(objM3125constructorimpl) != null) {
            objM3125constructorimpl = uy2Var.getClass().getName() + '@' + getHexAddress(uy2Var);
        }
        return (String) objM3125constructorimpl;
    }
}
