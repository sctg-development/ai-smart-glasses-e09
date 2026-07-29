package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class m6b<T, U> extends x3<T, T> {
    public final fm6<? super T, ? extends eeb<U>> b;

    public static final class a<T, U> implements vgb<T>, p84 {
        public final vgb<? super T> a;
        public final fm6<? super T, ? extends eeb<U>> b;
        public p84 c;
        public final AtomicReference<p84> d = new AtomicReference<>();
        public volatile long e;
        public boolean f;

        /* JADX INFO: renamed from: m6b$a$a, reason: collision with other inner class name */
        public static final class C0536a<T, U> extends j94<U> {
            public final a<T, U> b;
            public final long c;
            public final T d;
            public boolean e;
            public final AtomicBoolean f = new AtomicBoolean();

            public C0536a(a<T, U> aVar, long j, T t) {
                this.b = aVar;
                this.c = j;
                this.d = t;
            }

            public void b() {
                if (this.f.compareAndSet(false, true)) {
                    this.b.a(this.c, this.d);
                }
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
            public void onComplete() {
                if (this.e) {
                    return;
                }
                this.e = true;
                b();
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                if (this.e) {
                    exd.onError(th);
                } else {
                    this.e = true;
                    this.b.onError(th);
                }
            }

            @Override // defpackage.vgb
            public void onNext(U u) {
                if (this.e) {
                    return;
                }
                this.e = true;
                dispose();
                b();
            }
        }

        public a(vgb<? super T> vgbVar, fm6<? super T, ? extends eeb<U>> fm6Var) {
            this.a = vgbVar;
            this.b = fm6Var;
        }

        public void a(long j, T t) {
            if (j == this.e) {
                this.a.onNext(t);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
            d94.dispose(this.d);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            p84 p84Var = this.d.get();
            if (p84Var != d94.DISPOSED) {
                C0536a c0536a = (C0536a) p84Var;
                if (c0536a != null) {
                    c0536a.b();
                }
                d94.dispose(this.d);
                this.a.onComplete();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            d94.dispose(this.d);
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            long j = this.e + 1;
            this.e = j;
            p84 p84Var = this.d.get();
            if (p84Var != null) {
                p84Var.dispose();
            }
            try {
                eeb eebVar = (eeb) d3b.requireNonNull(this.b.apply(t), "The ObservableSource supplied is null");
                C0536a c0536a = new C0536a(this, j, t);
                if (fra.a(this.d, p84Var, c0536a)) {
                    eebVar.subscribe(c0536a);
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                dispose();
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public m6b(eeb<T> eebVar, fm6<? super T, ? extends eeb<U>> fm6Var) {
        super(eebVar);
        this.b = fm6Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(new pie(vgbVar), this.b));
    }
}
