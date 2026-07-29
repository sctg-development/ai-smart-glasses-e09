package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class zy2 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements uy2<T> {
        public final /* synthetic */ y03 a;
        public final /* synthetic */ gm6<lpd<? extends T>, u1h> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(y03 y03Var, gm6<? super lpd<? extends T>, u1h> gm6Var) {
            this.a = y03Var;
            this.b = gm6Var;
        }

        @Override // defpackage.uy2
        public y03 getContext() {
            return this.a;
        }

        @Override // defpackage.uy2
        public void resumeWith(Object obj) {
            this.b.invoke(lpd.m3124boximpl(obj));
        }
    }

    @bq7
    @nxe(version = "1.3")
    private static final <T> uy2<T> Continuation(y03 y03Var, gm6<? super lpd<? extends T>, u1h> gm6Var) {
        t08.checkNotNullParameter(y03Var, "context");
        t08.checkNotNullParameter(gm6Var, "resumeWith");
        return new a(y03Var, gm6Var);
    }

    @dza
    @nxe(version = "1.3")
    public static final <T> uy2<u1h> createCoroutine(@dza gm6<? super uy2<? super T>, ? extends Object> gm6Var, @dza uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(gm6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        return new d2e(v08.intercepted(v08.createCoroutineUnintercepted(gm6Var, uy2Var)), w08.getCOROUTINE_SUSPENDED());
    }

    private static final y03 getCoroutineContext() {
        throw new bza("Implemented as intrinsic");
    }

    @bq7
    @nxe(version = "1.3")
    public static /* synthetic */ void getCoroutineContext$annotations() {
    }

    @bq7
    @nxe(version = "1.3")
    private static final <T> void resume(uy2<? super T> uy2Var, T t) {
        t08.checkNotNullParameter(uy2Var, "<this>");
        lpd.a aVar = lpd.b;
        uy2Var.resumeWith(lpd.m3125constructorimpl(t));
    }

    @bq7
    @nxe(version = "1.3")
    private static final <T> void resumeWithException(uy2<? super T> uy2Var, Throwable th) {
        t08.checkNotNullParameter(uy2Var, "<this>");
        t08.checkNotNullParameter(th, "exception");
        lpd.a aVar = lpd.b;
        uy2Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
    }

    @nxe(version = "1.3")
    public static final <T> void startCoroutine(@dza gm6<? super uy2<? super T>, ? extends Object> gm6Var, @dza uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(gm6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        uy2 uy2VarIntercepted = v08.intercepted(v08.createCoroutineUnintercepted(gm6Var, uy2Var));
        lpd.a aVar = lpd.b;
        uy2VarIntercepted.resumeWith(lpd.m3125constructorimpl(u1h.a));
    }

    @bq7
    @nxe(version = "1.3")
    private static final <T> Object suspendCoroutine(gm6<? super uy2<? super T>, u1h> gm6Var, uy2<? super T> uy2Var) throws Throwable {
        wp7.mark(0);
        d2e d2eVar = new d2e(v08.intercepted(uy2Var));
        gm6Var.invoke(d2eVar);
        Object orThrow = d2eVar.getOrThrow();
        if (orThrow == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        wp7.mark(1);
        return orThrow;
    }

    @dza
    @nxe(version = "1.3")
    public static final <R, T> uy2<u1h> createCoroutine(@dza wm6<? super R, ? super uy2<? super T>, ? extends Object> wm6Var, R r, @dza uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(wm6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        return new d2e(v08.intercepted(v08.createCoroutineUnintercepted(wm6Var, r, uy2Var)), w08.getCOROUTINE_SUSPENDED());
    }

    @nxe(version = "1.3")
    public static final <R, T> void startCoroutine(@dza wm6<? super R, ? super uy2<? super T>, ? extends Object> wm6Var, R r, @dza uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(wm6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        uy2 uy2VarIntercepted = v08.intercepted(v08.createCoroutineUnintercepted(wm6Var, r, uy2Var));
        lpd.a aVar = lpd.b;
        uy2VarIntercepted.resumeWith(lpd.m3125constructorimpl(u1h.a));
    }
}
