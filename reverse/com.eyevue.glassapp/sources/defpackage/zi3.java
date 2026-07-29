package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class zi3 {
    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @nxe(version = "1.3")
    public static final <T> uy2<T> probeCoroutineCreated(@dza uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(uy2Var, "completion");
        return uy2Var;
    }

    @nxe(version = "1.3")
    public static final void probeCoroutineResumed(@dza uy2<?> uy2Var) {
        t08.checkNotNullParameter(uy2Var, svg.a.L);
    }

    @nxe(version = "1.3")
    public static final void probeCoroutineSuspended(@dza uy2<?> uy2Var) {
        t08.checkNotNullParameter(uy2Var, svg.a.L);
    }
}
