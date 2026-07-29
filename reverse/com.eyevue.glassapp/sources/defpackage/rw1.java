package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class rw1 extends a78 {

    @dza
    @cb8
    public final mo1<?> e;

    public rw1(@dza mo1<?> mo1Var) {
        this.e = mo1Var;
    }

    @Override // defpackage.a78
    public boolean getOnCancelling() {
        return true;
    }

    @Override // defpackage.a78
    public void invoke(@k1b Throwable th) {
        mo1<?> mo1Var = this.e;
        mo1Var.parentCancelled$kotlinx_coroutines_core(mo1Var.getContinuationCancellationCause(getJob()));
    }
}
