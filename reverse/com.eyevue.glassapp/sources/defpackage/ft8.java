package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nLimitedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcherKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
public final class ft8 {
    public static final void checkParallelism(int i) {
        if (i >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i).toString());
    }

    @dza
    public static final g13 namedOrThis(@dza g13 g13Var, @k1b String str) {
        return str != null ? new gsa(g13Var, str) : g13Var;
    }
}
