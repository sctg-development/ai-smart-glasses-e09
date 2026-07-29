package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public abstract class dp2<T> extends AtomicInteger implements u76<T> {
    private static final long serialVersionUID = -3214213361171757852L;
    public boolean C;
    public final mb0 a = new mb0();
    public final int b;
    public final yw4 c;
    public exe<T> d;
    public vof e;
    public volatile boolean f;
    public volatile boolean m;

    public dp2(int prefetch, yw4 errorMode) {
        this.c = errorMode;
        this.b = prefetch;
    }

    public void a() {
    }

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public final void e() {
        this.m = true;
        this.e.cancel();
        b();
        this.a.tryTerminateAndReport();
        if (getAndIncrement() == 0) {
            this.d.clear();
            a();
        }
    }

    @Override // defpackage.oof
    public final void onComplete() {
        this.f = true;
        c();
    }

    @Override // defpackage.oof
    public final void onError(Throwable t) {
        if (this.a.tryAddThrowableOrReport(t)) {
            if (this.c == yw4.IMMEDIATE) {
                b();
            }
            this.f = true;
            c();
        }
    }

    @Override // defpackage.oof
    public final void onNext(T t) {
        if (t == null || this.d.offer(t)) {
            c();
        } else {
            this.e.cancel();
            onError(new qfa("queue full?!"));
        }
    }

    @Override // defpackage.u76, defpackage.oof
    public final void onSubscribe(vof s) {
        if (bpf.validate(this.e, s)) {
            this.e = s;
            if (s instanceof r5d) {
                r5d r5dVar = (r5d) s;
                int iRequestFusion = r5dVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.d = r5dVar;
                    this.C = true;
                    this.f = true;
                    d();
                    c();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.d = r5dVar;
                    d();
                    this.e.request(this.b);
                    return;
                }
            }
            this.d = new rcf(this.b);
            d();
            this.e.request(this.b);
        }
    }
}
