package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i94<T> implements wgb<T>, o84 {
    public final AtomicReference<o84> a = new AtomicReference<>();

    public void a() {
    }

    @Override // defpackage.o84
    public final void dispose() {
        c94.dispose(this.a);
    }

    @Override // defpackage.o84
    public final boolean isDisposed() {
        return this.a.get() == c94.DISPOSED;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public final void onSubscribe(@iya o84 d) {
        if (qt4.setOnce(this.a, d, getClass())) {
            a();
        }
    }
}
