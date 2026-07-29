package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ifb<T> extends x3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final d6e d;
    public final boolean e;

    public static final class a<T> extends AtomicInteger implements vgb<T>, p84, Runnable {
        private static final long serialVersionUID = -8296689127439125014L;
        public volatile boolean C;
        public Throwable F;
        public volatile boolean H;
        public volatile boolean L;
        public boolean M;
        public final vgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e.c d;
        public final boolean e;
        public final AtomicReference<T> f = new AtomicReference<>();
        public p84 m;

        public a(vgb<? super T> vgbVar, long j, TimeUnit timeUnit, d6e.c cVar, boolean z) {
            this.a = vgbVar;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
            this.e = z;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<T> atomicReference = this.f;
            vgb<? super T> vgbVar = this.a;
            int iAddAndGet = 1;
            while (!this.H) {
                boolean z = this.C;
                if (z && this.F != null) {
                    atomicReference.lazySet(null);
                    vgbVar.onError(this.F);
                    this.d.dispose();
                    return;
                }
                boolean z2 = atomicReference.get() == null;
                if (z) {
                    T andSet = atomicReference.getAndSet(null);
                    if (!z2 && this.e) {
                        vgbVar.onNext(andSet);
                    }
                    vgbVar.onComplete();
                    this.d.dispose();
                    return;
                }
                if (z2) {
                    if (this.L) {
                        this.M = false;
                        this.L = false;
                    }
                } else if (!this.M || this.L) {
                    vgbVar.onNext(atomicReference.getAndSet(null));
                    this.L = false;
                    this.M = true;
                    this.d.schedule(this, this.b, this.c);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // defpackage.p84
        public void dispose() {
            this.H = true;
            this.m.dispose();
            this.d.dispose();
            if (getAndIncrement() == 0) {
                this.f.lazySet(null);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.H;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.C = true;
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.F = th;
            this.C = true;
            a();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.f.set(t);
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.m, p84Var)) {
                this.m = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.L = true;
            a();
        }
    }

    public ifb(Observable<T> observable, long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        super(observable);
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
        this.e = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b, this.c, this.d.createWorker(), this.e));
    }
}
