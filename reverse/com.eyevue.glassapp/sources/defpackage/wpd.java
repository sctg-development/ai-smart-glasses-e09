package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class wpd<T> implements m1f<T> {
    public final AtomicReference<p84> a;
    public final m1f<? super T> b;

    public wpd(AtomicReference<p84> atomicReference, m1f<? super T> m1fVar) {
        this.a = atomicReference;
        this.b = m1fVar;
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        this.b.onError(th);
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        d94.replace(this.a, p84Var);
    }

    @Override // defpackage.m1f
    public void onSuccess(T t) {
        this.b.onSuccess(t);
    }
}
