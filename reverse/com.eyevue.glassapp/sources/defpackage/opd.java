package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Result.kt\nkotlin/ResultKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,340:1\n1#2:341\n*E\n"})
public final class opd {
    @dza
    @nxe(version = "1.3")
    @o1d
    public static final Object createFailure(@dza Throwable th) {
        t08.checkNotNullParameter(th, "exception");
        return new lpd.b(th);
    }

    @bq7
    @nxe(version = "1.3")
    private static final <R, T> R fold(Object obj, gm6<? super T, ? extends R> gm6Var, gm6<? super Throwable, ? extends R> gm6Var2) {
        t08.checkNotNullParameter(gm6Var, "onSuccess");
        t08.checkNotNullParameter(gm6Var2, "onFailure");
        Throwable thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(obj);
        return thM3128exceptionOrNullimpl == null ? gm6Var.invoke(obj) : gm6Var2.invoke(thM3128exceptionOrNullimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    @nxe(version = "1.3")
    private static final <R, T extends R> R getOrDefault(Object obj, R r) {
        return lpd.m3131isFailureimpl(obj) ? r : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    @nxe(version = "1.3")
    private static final <R, T extends R> R getOrElse(Object obj, gm6<? super Throwable, ? extends R> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "onFailure");
        Throwable thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(obj);
        return thM3128exceptionOrNullimpl == null ? obj : gm6Var.invoke(thM3128exceptionOrNullimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    @nxe(version = "1.3")
    private static final <T> T getOrThrow(Object obj) {
        throwOnFailure(obj);
        return obj;
    }

    @bq7
    @nxe(version = "1.3")
    private static final <R, T> Object map(Object obj, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "transform");
        if (!lpd.m3132isSuccessimpl(obj)) {
            return lpd.m3125constructorimpl(obj);
        }
        lpd.a aVar = lpd.b;
        return lpd.m3125constructorimpl(gm6Var.invoke(obj));
    }

    @bq7
    @nxe(version = "1.3")
    private static final <R, T> Object mapCatching(Object obj, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "transform");
        if (!lpd.m3132isSuccessimpl(obj)) {
            return lpd.m3125constructorimpl(obj);
        }
        try {
            lpd.a aVar = lpd.b;
            return lpd.m3125constructorimpl(gm6Var.invoke(obj));
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            return lpd.m3125constructorimpl(createFailure(th));
        }
    }

    @bq7
    @nxe(version = "1.3")
    private static final <T> Object onFailure(Object obj, gm6<? super Throwable, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "action");
        Throwable thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(obj);
        if (thM3128exceptionOrNullimpl != null) {
            gm6Var.invoke(thM3128exceptionOrNullimpl);
        }
        return obj;
    }

    @bq7
    @nxe(version = "1.3")
    private static final <T> Object onSuccess(Object obj, gm6<? super T, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "action");
        if (lpd.m3132isSuccessimpl(obj)) {
            gm6Var.invoke(obj);
        }
        return obj;
    }

    @bq7
    @nxe(version = "1.3")
    private static final <R, T extends R> Object recover(Object obj, gm6<? super Throwable, ? extends R> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "transform");
        Throwable thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(obj);
        if (thM3128exceptionOrNullimpl == null) {
            return obj;
        }
        lpd.a aVar = lpd.b;
        return lpd.m3125constructorimpl(gm6Var.invoke(thM3128exceptionOrNullimpl));
    }

    @bq7
    @nxe(version = "1.3")
    private static final <R, T extends R> Object recoverCatching(Object obj, gm6<? super Throwable, ? extends R> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "transform");
        Throwable thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(obj);
        if (thM3128exceptionOrNullimpl == null) {
            return obj;
        }
        try {
            lpd.a aVar = lpd.b;
            return lpd.m3125constructorimpl(gm6Var.invoke(thM3128exceptionOrNullimpl));
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            return lpd.m3125constructorimpl(createFailure(th));
        }
    }

    @bq7
    @nxe(version = "1.3")
    private static final <R> Object runCatching(dm6<? extends R> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "block");
        try {
            lpd.a aVar = lpd.b;
            return lpd.m3125constructorimpl(dm6Var.invoke());
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            return lpd.m3125constructorimpl(createFailure(th));
        }
    }

    @nxe(version = "1.3")
    @o1d
    public static final void throwOnFailure(@dza Object obj) {
        if (obj instanceof lpd.b) {
            throw ((lpd.b) obj).a;
        }
    }

    @bq7
    @nxe(version = "1.3")
    private static final <T, R> Object runCatching(T t, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "block");
        try {
            lpd.a aVar = lpd.b;
            return lpd.m3125constructorimpl(gm6Var.invoke(t));
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            return lpd.m3125constructorimpl(createFailure(th));
        }
    }
}
