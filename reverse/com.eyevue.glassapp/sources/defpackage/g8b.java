package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class g8b<T> extends ie2 implements qo6<T> {
    public final eeb<T> a;
    public final fm6<? super T, ? extends ai2> b;
    public final boolean c;

    public static final class a<T> extends AtomicInteger implements p84, vgb<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        public final nh2 a;
        public final fm6<? super T, ? extends ai2> c;
        public final boolean d;
        public p84 f;
        public volatile boolean m;
        public final nb0 b = new nb0();
        public final xm2 e = new xm2();

        /* JADX INFO: renamed from: g8b$a$a, reason: collision with other inner class name */
        public final class C0373a extends AtomicReference<p84> implements nh2, p84 {
            private static final long serialVersionUID = 8606673141535671828L;

            public C0373a() {
            }

            @Override // defpackage.p84
            public void dispose() {
                d94.dispose(this);
            }

            @Override // defpackage.p84
            public boolean isDisposed() {
                return d94.isDisposed(get());
            }

            @Override // defpackage.nh2
            public void onComplete() {
                a.this.a(this);
            }

            @Override // defpackage.nh2
            public void onError(Throwable th) {
                a.this.b(this, th);
            }

            @Override // defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }
        }

        public a(nh2 nh2Var, fm6<? super T, ? extends ai2> fm6Var, boolean z) {
            this.a = nh2Var;
            this.c = fm6Var;
            this.d = z;
            lazySet(1);
        }

        public void a(a<T>.C0373a c0373a) {
            this.e.delete(c0373a);
            onComplete();
        }

        public void b(a<T>.C0373a c0373a, Throwable th) {
            this.e.delete(c0373a);
            onError(th);
        }

        @Override // defpackage.p84
        public void dispose() {
            this.m = true;
            this.f.dispose();
            this.e.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable thTerminate = this.b.terminate();
                if (thTerminate != null) {
                    this.a.onError(thTerminate);
                } else {
                    this.a.onComplete();
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.b.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (this.d) {
                if (decrementAndGet() == 0) {
                    this.a.onError(this.b.terminate());
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                this.a.onError(this.b.terminate());
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            try {
                ai2 ai2Var = (ai2) d3b.requireNonNull(this.c.apply(t), "The mapper returned a null CompletableSource");
                getAndIncrement();
                C0373a c0373a = new C0373a();
                if (this.m || !this.e.add(c0373a)) {
                    return;
                }
                ai2Var.subscribe(c0373a);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.f.dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.f, p84Var)) {
                this.f = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public g8b(eeb<T> eebVar, fm6<? super T, ? extends ai2> fm6Var, boolean z) {
        this.a = eebVar;
        this.b = fm6Var;
        this.c = z;
    }

    @Override // defpackage.qo6
    public Observable<T> fuseToObservable() {
        return exd.onAssembly(new e8b(this.a, this.b, this.c));
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var, this.b, this.c));
    }
}
