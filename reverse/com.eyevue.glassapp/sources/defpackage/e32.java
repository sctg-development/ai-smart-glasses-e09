package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class e32 implements AutoCloseable, r13 {

    @dza
    public final y03 a;

    public e32(@dza y03 y03Var) {
        t08.checkNotNullParameter(y03Var, "coroutineContext");
        this.a = y03Var;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        z68.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }

    @Override // defpackage.r13
    @dza
    public y03 getCoroutineContext() {
        return this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e32(@dza r13 r13Var) {
        this(r13Var.getCoroutineContext());
        t08.checkNotNullParameter(r13Var, "coroutineScope");
    }
}
