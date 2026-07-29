package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class mcg<U, T extends U> extends c8e<T> implements Runnable {

    @cb8
    public final long e;

    public mcg(long j, @dza uy2<? super U> uy2Var) {
        super(uy2Var.getContext(), uy2Var);
        this.e = j;
    }

    @Override // defpackage.w0, defpackage.b78
    @dza
    public String nameString$kotlinx_coroutines_core() {
        return super.nameString$kotlinx_coroutines_core() + "(timeMillis=" + this.e + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        cancelCoroutine(pcg.TimeoutCancellationException(this.e, qw3.getDelay(getContext()), this));
    }
}
