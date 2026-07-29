package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class hod<T> implements vgb<T>, p84 {
    public final AtomicReference<p84> a = new AtomicReference<>();
    public final vv8 b = new vv8();

    public void a() {
    }

    public final void add(@hya p84 p84Var) {
        d3b.requireNonNull(p84Var, "resource is null");
        this.b.add(p84Var);
    }

    @Override // defpackage.p84
    public final void dispose() {
        if (d94.dispose(this.a)) {
            this.b.dispose();
        }
    }

    @Override // defpackage.p84
    public final boolean isDisposed() {
        return d94.isDisposed(this.a.get());
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public final void onSubscribe(p84 p84Var) {
        if (rt4.setOnce(this.a, p84Var, getClass())) {
            a();
        }
    }
}
