package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class adb<T> extends w3<T, T> {
    public final deb<?> b;
    public final boolean c;

    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = -3029755663834015785L;
        public final AtomicInteger e;
        public volatile boolean f;

        public a(wgb<? super T> actual, deb<?> other) {
            super(actual, other);
            this.e = new AtomicInteger();
        }

        @Override // adb.c
        public void a() {
            this.f = true;
            if (this.e.getAndIncrement() == 0) {
                b();
                this.a.onComplete();
            }
        }

        @Override // adb.c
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

        public b(wgb<? super T> actual, deb<?> other) {
            super(actual, other);
        }

        @Override // adb.c
        public void a() {
            this.a.onComplete();
        }

        @Override // adb.c
        public void c() {
            b();
        }
    }

    public static abstract class c<T> extends AtomicReference<T> implements wgb<T>, o84 {
        private static final long serialVersionUID = -3517602651313910099L;
        public final wgb<? super T> a;
        public final deb<?> b;
        public final AtomicReference<o84> c = new AtomicReference<>();
        public o84 d;

        public c(wgb<? super T> actual, deb<?> other) {
            this.a = actual;
            this.b = other;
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

        public boolean d(o84 o) {
            return c94.setOnce(this.c, o);
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.c);
            this.d.dispose();
        }

        public void error(Throwable e) {
            this.d.dispose();
            this.a.onError(e);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.get() == c94.DISPOSED;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            c94.dispose(this.c);
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            c94.dispose(this.c);
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
                if (this.c.get() == null) {
                    this.b.subscribe(new d(this));
                }
            }
        }
    }

    public static final class d<T> implements wgb<Object> {
        public final c<T> a;

        public d(c<T> parent) {
            this.a = parent;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.complete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.error(t);
        }

        @Override // defpackage.wgb
        public void onNext(Object t) {
            this.a.c();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            this.a.d(d);
        }
    }

    public adb(deb<T> source, deb<?> other, boolean emitLast) {
        super(source);
        this.b = other;
        this.c = emitLast;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        oie oieVar = new oie(t);
        if (this.c) {
            this.a.subscribe(new a(oieVar, this.b));
        } else {
            this.a.subscribe(new b(oieVar, this.b));
        }
    }
}
