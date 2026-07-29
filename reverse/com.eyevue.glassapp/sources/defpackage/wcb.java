package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class wcb<T> extends w3<T, T> {
    public final im6<? super c4b<Throwable>, ? extends deb<?>> b;

    public static final class a<T> extends AtomicInteger implements wgb<T>, o84 {
        private static final long serialVersionUID = 802743776666017014L;
        public volatile boolean C;
        public final wgb<? super T> a;
        public final fof<Throwable> d;
        public final deb<T> m;
        public final AtomicInteger b = new AtomicInteger();
        public final mb0 c = new mb0();
        public final a<T>.C0760a e = new C0760a();
        public final AtomicReference<o84> f = new AtomicReference<>();

        /* JADX INFO: renamed from: wcb$a$a, reason: collision with other inner class name */
        public final class C0760a extends AtomicReference<o84> implements wgb<Object> {
            private static final long serialVersionUID = 3254781284376480842L;

            public C0760a() {
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onComplete() {
                a.this.a();
            }

            @Override // defpackage.wgb
            public void onError(Throwable e) {
                a.this.b(e);
            }

            @Override // defpackage.wgb
            public void onNext(Object t) {
                a.this.c();
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }
        }

        public a(wgb<? super T> actual, fof<Throwable> signaller, deb<T> source) {
            this.a = actual;
            this.d = signaller;
            this.m = source;
        }

        public void a() {
            c94.dispose(this.f);
            q17.onComplete(this.a, this, this.c);
        }

        public void b(Throwable ex) {
            c94.dispose(this.f);
            q17.onError(this.a, ex, this, this.c);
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

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.f);
            c94.dispose(this.e);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.f.get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            c94.dispose(this.e);
            q17.onComplete(this.a, this, this.c);
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            c94.replace(this.f, null);
            this.C = false;
            this.d.onNext(e);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            q17.onNext(this.a, t, this, this.c);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.replace(this.f, d);
        }
    }

    public wcb(deb<T> source, im6<? super c4b<Throwable>, ? extends deb<?>> handler) {
        super(source);
        this.b = handler;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        fof<T> serialized = m1d.create().toSerialized();
        try {
            deb<?> debVarApply = this.b.apply(serialized);
            Objects.requireNonNull(debVarApply, "The handler returned a null ObservableSource");
            deb<?> debVar = debVarApply;
            a aVar = new a(observer, serialized, this.a);
            observer.onSubscribe(aVar);
            debVar.subscribe(aVar.e);
            aVar.d();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
