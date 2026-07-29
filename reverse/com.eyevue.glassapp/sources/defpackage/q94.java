package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q94<T> implements u76<T>, o84 {
    public final AtomicReference<vof> a = new AtomicReference<>();

    public final void a() {
        dispose();
    }

    public void b() {
        this.a.get().request(Long.MAX_VALUE);
    }

    public final void c(long n) {
        this.a.get().request(n);
    }

    @Override // defpackage.o84
    public final void dispose() {
        bpf.cancel(this.a);
    }

    @Override // defpackage.o84
    public final boolean isDisposed() {
        return this.a.get() == bpf.CANCELLED;
    }

    @Override // defpackage.u76, defpackage.oof
    public final void onSubscribe(vof s) {
        if (qt4.setOnce(this.a, s, getClass())) {
            b();
        }
    }
}
