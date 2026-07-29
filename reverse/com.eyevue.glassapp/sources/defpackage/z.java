package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class z<T, R> extends AtomicInteger implements u76<T>, vof {
    private static final long serialVersionUID = -5050301752721603566L;
    public final oof<? super R> a;
    public vof b;
    public volatile boolean c;
    public Throwable d;
    public volatile boolean e;
    public final AtomicLong f = new AtomicLong();
    public final AtomicReference<R> m = new AtomicReference<>();

    public z(oof<? super R> downstream) {
        this.a = downstream;
    }

    public boolean a(boolean d, boolean empty, oof<?> a, AtomicReference<R> q) {
        if (this.e) {
            q.lazySet(null);
            return true;
        }
        if (!d) {
            return false;
        }
        Throwable th = this.d;
        if (th != null) {
            q.lazySet(null);
            a.onError(th);
            return true;
        }
        if (!empty) {
            return false;
        }
        a.onComplete();
        return true;
    }

    public void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        oof<? super R> oofVar = this.a;
        AtomicLong atomicLong = this.f;
        AtomicReference<R> atomicReference = this.m;
        int iAddAndGet = 1;
        do {
            long j = 0;
            while (true) {
                if (j == atomicLong.get()) {
                    break;
                }
                boolean z = this.c;
                R andSet = atomicReference.getAndSet(null);
                boolean z2 = andSet == null;
                if (a(z, z2, oofVar, atomicReference)) {
                    return;
                }
                if (z2) {
                    break;
                }
                oofVar.onNext(andSet);
                j++;
            }
            if (j == atomicLong.get()) {
                if (a(this.c, atomicReference.get() == null, oofVar, atomicReference)) {
                    return;
                }
            }
            if (j != 0) {
                wm0.produced(atomicLong, j);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // defpackage.vof
    public void cancel() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.b.cancel();
        if (getAndIncrement() == 0) {
            this.m.lazySet(null);
        }
    }

    @Override // defpackage.oof
    public void onComplete() {
        this.c = true;
        b();
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        this.d = t;
        this.c = true;
        b();
    }

    public abstract void onNext(T t);

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(vof s) {
        if (bpf.validate(this.b, s)) {
            this.b = s;
            this.a.onSubscribe(this);
            s.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.vof
    public void request(long n) {
        if (bpf.validate(n)) {
            wm0.add(this.f, n);
            b();
        }
    }
}
