package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public abstract class qod<T> implements v76<T>, p84 {
    public final AtomicReference<vof> a = new AtomicReference<>();
    public final vv8 b = new vv8();
    public final AtomicLong c = new AtomicLong();

    public void a() {
        b(Long.MAX_VALUE);
    }

    public final void add(p84 p84Var) {
        d3b.requireNonNull(p84Var, "resource is null");
        this.b.add(p84Var);
    }

    public final void b(long j) {
        cpf.deferredRequest(this.a, this.c, j);
    }

    @Override // defpackage.p84
    public final void dispose() {
        if (cpf.cancel(this.a)) {
            this.b.dispose();
        }
    }

    @Override // defpackage.p84
    public final boolean isDisposed() {
        return this.a.get() == cpf.CANCELLED;
    }

    @Override // defpackage.v76, defpackage.oof
    public final void onSubscribe(vof vofVar) {
        if (rt4.setOnce(this.a, vofVar, getClass())) {
            long andSet = this.c.getAndSet(0L);
            if (andSet != 0) {
                vofVar.request(andSet);
            }
            a();
        }
    }
}
