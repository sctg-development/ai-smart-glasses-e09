package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nExecutors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Executors.kt\nkotlinx/coroutines/ResumeUndispatchedRunnable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n1#2:212\n*E\n"})
public final class xpd implements Runnable {

    @dza
    public final g13 a;

    @dza
    public final ko1<u1h> b;

    /* JADX WARN: Multi-variable type inference failed */
    public xpd(@dza g13 g13Var, @dza ko1<? super u1h> ko1Var) {
        this.a = g13Var;
        this.b = ko1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.resumeUndispatched(this.a, u1h.a);
    }
}
