package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public abstract class p94<T> implements v76<T>, p84 {
    public final AtomicReference<vof> a = new AtomicReference<>();

    public final void a() {
        dispose();
    }

    public void b() {
        this.a.get().request(Long.MAX_VALUE);
    }

    public final void c(long j) {
        this.a.get().request(j);
    }

    @Override // defpackage.p84
    public final void dispose() {
        cpf.cancel(this.a);
    }

    @Override // defpackage.p84
    public final boolean isDisposed() {
        return this.a.get() == cpf.CANCELLED;
    }

    @Override // defpackage.v76, defpackage.oof
    public final void onSubscribe(vof vofVar) {
        if (rt4.setOnce(this.a, vofVar, getClass())) {
            b();
        }
    }
}
