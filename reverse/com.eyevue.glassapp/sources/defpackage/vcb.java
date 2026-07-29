package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class vcb<T> extends x3<T, T> {
    public final fm6<? super Observable<Throwable>, ? extends eeb<?>> b;

    public static final class a<T> extends AtomicInteger implements vgb<T>, p84 {
        private static final long serialVersionUID = 802743776666017014L;
        public volatile boolean C;
        public final vgb<? super T> a;
        public final eof<Throwable> d;
        public final eeb<T> m;
        public final AtomicInteger b = new AtomicInteger();
        public final nb0 c = new nb0();
        public final a<T>.C0736a e = new C0736a();
        public final AtomicReference<p84> f = new AtomicReference<>();

        /* JADX INFO: renamed from: vcb$a$a, reason: collision with other inner class name */
        public final class C0736a extends AtomicReference<p84> implements vgb<Object> {
            private static final long serialVersionUID = 3254781284376480842L;

            public C0736a() {
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
            public void onComplete() {
                a.this.a();
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                a.this.b(th);
            }

            @Override // defpackage.vgb
            public void onNext(Object obj) {
                a.this.c();
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }
        }

        public a(vgb<? super T> vgbVar, eof<Throwable> eofVar, eeb<T> eebVar) {
            this.a = vgbVar;
            this.d = eofVar;
            this.m = eebVar;
        }

        public void a() {
            d94.dispose(this.f);
            r17.onComplete(this.a, this, this.c);
        }

        public void b(Throwable th) {
            d94.dispose(this.f);
            r17.onError(this.a, th, this, this.c);
        }

        public void c() {
            d();
        }

        public void d() {
            if (this.b.getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.C) {
                        this.C = true;
                        this.m.subscribe(this);
                    }
                    if (this.b.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.f);
            d94.dispose(this.e);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.f.get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            d94.dispose(this.e);
            r17.onComplete(this.a, this, this.c);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            d94.replace(this.f, null);
            this.C = false;
            this.d.onNext(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            r17.onNext(this.a, t, this, this.c);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.replace(this.f, p84Var);
        }
    }

    public vcb(eeb<T> eebVar, fm6<? super Observable<Throwable>, ? extends eeb<?>> fm6Var) {
        super(eebVar);
        this.b = fm6Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        eof<T> serialized = n1d.create().toSerialized();
        try {
            eeb eebVar = (eeb) d3b.requireNonNull(this.b.apply(serialized), "The handler returned a null ObservableSource");
            a aVar = new a(vgbVar, serialized, this.a);
            vgbVar.onSubscribe(aVar);
            eebVar.subscribe(aVar.e);
            aVar.d();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, vgbVar);
        }
    }
}
