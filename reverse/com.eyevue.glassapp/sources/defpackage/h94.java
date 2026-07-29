package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h94<T> implements zv9<T>, p84 {
    public final AtomicReference<p84> a = new AtomicReference<>();

    public void a() {
    }

    @Override // defpackage.p84
    public final void dispose() {
        d94.dispose(this.a);
    }

    @Override // defpackage.p84
    public final boolean isDisposed() {
        return this.a.get() == d94.DISPOSED;
    }

    @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
    public final void onSubscribe(@hya p84 p84Var) {
        if (rt4.setOnce(this.a, p84Var, getClass())) {
            a();
        }
    }
}
