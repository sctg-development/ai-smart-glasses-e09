package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/ResumeAwaitOnCompletion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1583:1\n1#2:1584\n*E\n"})
public final class rpd<T> extends a78 {

    @dza
    public final mo1<T> e;

    /* JADX WARN: Multi-variable type inference failed */
    public rpd(@dza mo1<? super T> mo1Var) {
        this.e = mo1Var;
    }

    @Override // defpackage.a78
    public boolean getOnCancelling() {
        return false;
    }

    @Override // defpackage.a78
    public void invoke(@k1b Throwable th) {
        Object state$kotlinx_coroutines_core = getJob().getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof xi2) {
            mo1<T> mo1Var = this.e;
            lpd.a aVar = lpd.b;
            mo1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(((xi2) state$kotlinx_coroutines_core).a)));
        } else {
            mo1<T> mo1Var2 = this.e;
            lpd.a aVar2 = lpd.b;
            mo1Var2.resumeWith(lpd.m3125constructorimpl(c78.unboxState(state$kotlinx_coroutines_core)));
        }
    }
}
