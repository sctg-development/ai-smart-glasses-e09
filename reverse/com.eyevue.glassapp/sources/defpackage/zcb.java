package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class zcb<T> extends x3<T, T> {
    public final eeb<?> b;
    public final boolean c;

    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = -3029755663834015785L;
        public final AtomicInteger e;
        public volatile boolean f;

        public a(vgb<? super T> vgbVar, eeb<?> eebVar) {
            super(vgbVar, eebVar);
            this.e = new AtomicInteger();
        }

        @Override // zcb.c
        public void a() {
            this.f = true;
            if (this.e.getAndIncrement() == 0) {
                b();
                this.a.onComplete();
            }
        }

        @Override // zcb.c
        public void c() {
            if (this.e.getAndIncrement() == 0) {
                do {
                    boolean z = this.f;
                    b();
                    if (z) {
                        this.a.onComplete();
                        return;
                    }
                } while (this.e.decrementAndGet() != 0);
            }
        }
    }

    public static final class b<T> extends c<T> {
        private static final long serialVersionUID = -3029755663834015785L;

        public b(vgb<? super T> vgbVar, eeb<?> eebVar) {
            super(vgbVar, eebVar);
        }

        @Override // zcb.c
        public void a() {
            this.a.onComplete();
        }

        @Override // zcb.c
        public void c() {
            b();
        }
    }

    public static abstract class c<T> extends AtomicReference<T> implements vgb<T>, p84 {
        private static final long serialVersionUID = -3517602651313910099L;
        public final vgb<? super T> a;
        public final eeb<?> b;
        public final AtomicReference<p84> c = new AtomicReference<>();
        public p84 d;

        public c(vgb<? super T> vgbVar, eeb<?> eebVar) {
            this.a = vgbVar;
            this.b = eebVar;
        }

        public abstract void a();

        public void b() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.a.onNext(andSet);
            }
        }

        public abstract void c();

        public void complete() {
            this.d.dispose();
            a();
        }

        public boolean d(p84 p84Var) {
            return d94.setOnce(this.c, p84Var);
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.c);
            this.d.dispose();
        }

        public void error(Throwable th) {
            this.d.dispose();
            this.a.onError(th);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.get() == d94.DISPOSED;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            d94.dispose(this.c);
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            d94.dispose(this.c);
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
                if (this.c.get() == null) {
                    this.b.subscribe(new d(this));
                }
            }
        }
    }

    public static final class d<T> implements vgb<Object> {
        public final c<T> a;

        public d(c<T> cVar) {
            this.a = cVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.complete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.error(th);
        }

        @Override // defpackage.vgb
        public void onNext(Object obj) {
            this.a.c();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.d(p84Var);
        }
    }

    public zcb(eeb<T> eebVar, eeb<?> eebVar2, boolean z) {
        super(eebVar);
        this.b = eebVar2;
        this.c = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        pie pieVar = new pie(vgbVar);
        if (this.c) {
            this.a.subscribe(new a(pieVar, this.b));
        } else {
            this.a.subscribe(new b(pieVar, this.b));
        }
    }
}
