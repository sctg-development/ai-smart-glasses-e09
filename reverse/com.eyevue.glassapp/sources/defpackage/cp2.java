package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public abstract class cp2<T> extends AtomicInteger implements wgb<T>, o84 {
    private static final long serialVersionUID = -3214213361171757852L;
    public final mb0 a = new mb0();
    public final int b;
    public final yw4 c;
    public exe<T> d;
    public o84 e;
    public volatile boolean f;
    public volatile boolean m;

    public cp2(int prefetch, yw4 errorMode) {
        this.c = errorMode;
        this.b = prefetch;
    }

    public void a() {
    }

    public abstract void b();

    public abstract void c();

    public abstract void d();

    @Override // defpackage.o84
    public final void dispose() {
        this.m = true;
        this.e.dispose();
        b();
        this.a.tryTerminateAndReport();
        if (getAndIncrement() == 0) {
            this.d.clear();
            a();
        }
    }

    @Override // defpackage.o84
    public final boolean isDisposed() {
        return this.m;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public final void onComplete() {
        this.f = true;
        c();
    }

    @Override // defpackage.wgb
    public final void onError(Throwable t) {
        if (this.a.tryAddThrowableOrReport(t)) {
            if (this.c == yw4.IMMEDIATE) {
                b();
            }
            this.f = true;
            c();
        }
    }

    @Override // defpackage.wgb
    public final void onNext(T t) {
        if (t != null) {
            this.d.offer(t);
        }
        c();
    }

    @Override // defpackage.wgb, defpackage.yv9
    public final void onSubscribe(o84 d) {
        if (c94.validate(this.e, d)) {
            this.e = d;
            if (d instanceof j4d) {
                j4d j4dVar = (j4d) d;
                int iRequestFusion = j4dVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.d = j4dVar;
                    this.f = true;
                    d();
                    c();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.d = j4dVar;
                    d();
                    return;
                }
            }
            this.d = new tcf(this.b);
            d();
        }
    }
}
