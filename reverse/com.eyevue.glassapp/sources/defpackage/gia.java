package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nMonotonicFrameClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonotonicFrameClock.kt\nandroidx/compose/runtime/MonotonicFrameClockKt\n*L\n1#1,120:1\n66#1:121\n*S KotlinDebug\n*F\n+ 1 MonotonicFrameClock.kt\nandroidx/compose/runtime/MonotonicFrameClockKt\n*L\n108#1:121\n*E\n"})
public final class gia {

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nMonotonicFrameClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonotonicFrameClock.kt\nandroidx/compose/runtime/MonotonicFrameClockKt$withFrameMillis$2\n*L\n1#1,120:1\n*E\n"})
    public static final class a<R> extends ah8 implements gm6<Long, R> {
        public final /* synthetic */ gm6<Long, R> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super Long, ? extends R> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        public final R invoke(long j) {
            return this.a.invoke(Long.valueOf(j / 1000000));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Long l) {
            return invoke(l.longValue());
        }
    }

    @dza
    public static final fia getMonotonicFrameClock(@dza y03 y03Var) {
        fia fiaVar = (fia) y03Var.get(fia.K);
        if (fiaVar != null) {
            return fiaVar;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    @m55
    public static /* synthetic */ void getMonotonicFrameClock$annotations(y03 y03Var) {
    }

    @k1b
    public static final <R> Object withFrameMillis(@dza fia fiaVar, @dza gm6<? super Long, ? extends R> gm6Var, @dza uy2<? super R> uy2Var) {
        return fiaVar.withFrameNanos(new a(gm6Var), uy2Var);
    }

    private static final <R> Object withFrameMillis$$forInline(fia fiaVar, gm6<? super Long, ? extends R> gm6Var, uy2<? super R> uy2Var) {
        a aVar = new a(gm6Var);
        wp7.mark(0);
        Object objWithFrameNanos = fiaVar.withFrameNanos(aVar, uy2Var);
        wp7.mark(1);
        return objWithFrameNanos;
    }

    @k1b
    public static final <R> Object withFrameNanos(@dza gm6<? super Long, ? extends R> gm6Var, @dza uy2<? super R> uy2Var) {
        return getMonotonicFrameClock(uy2Var.getContext()).withFrameNanos(gm6Var, uy2Var);
    }

    @k1b
    public static final <R> Object withFrameMillis(@dza gm6<? super Long, ? extends R> gm6Var, @dza uy2<? super R> uy2Var) {
        return getMonotonicFrameClock(uy2Var.getContext()).withFrameNanos(new a(gm6Var), uy2Var);
    }
}
