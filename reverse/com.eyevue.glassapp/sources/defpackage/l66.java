package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class l66<T> extends vw5<T> {
    public final p1d<T> b;
    public final p1d<?> c;
    public final boolean d;

    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = -3029755663834015785L;
        public final AtomicInteger f;
        public volatile boolean m;

        public a(oof<? super T> actual, p1d<?> other) {
            super(actual, other);
            this.f = new AtomicInteger();
        }

        @Override // l66.c
        public void a() {
            this.m = true;
            if (this.f.getAndIncrement() == 0) {
                b();
                this.a.onComplete();
            }
        }

        @Override // l66.c
        public void c() {
            if (this.f.getAndIncrement() == 0) {
                do {
                    boolean z = this.m;
                    b();
                    if (z) {
                        this.a.onComplete();
                        return;
                    }
                } while (this.f.decrementAndGet() != 0);
            }
        }
    }

    public static final class b<T> extends c<T> {
        private static final long serialVersionUID = -3029755663834015785L;

        public b(oof<? super T> actual, p1d<?> other) {
            super(actual, other);
        }

        @Override // l66.c
        public void a() {
            this.a.onComplete();
        }

        @Override // l66.c
        public void c() {
            b();
        }
    }

    public static abstract class c<T> extends AtomicReference<T> implements u76<T>, vof {
        private static final long serialVersionUID = -3517602651313910099L;
        public final oof<? super T> a;
        public final p1d<?> b;
        public final AtomicLong c = new AtomicLong();
        public final AtomicReference<vof> d = new AtomicReference<>();
        public vof e;

        public c(oof<? super T> actual, p1d<?> other) {
            this.a = actual;
            this.b = other;
        }

        public abstract void a();

        public void b() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.c.get() != 0) {
                    this.a.onNext(andSet);
                    wm0.produced(this.c, 1L);
                } else {
                    cancel();
                    this.a.onError(new qfa("Couldn't emit value due to lack of requests!"));
                }
            }
        }

        public abstract void c();

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this.d);
            this.e.cancel();
        }

        public void complete() {
            this.e.cancel();
            a();
        }

        public void d(vof o) {
            bpf.setOnce(this.d, o, Long.MAX_VALUE);
        }

        public void error(Throwable e) {
            this.e.cancel();
            this.a.onError(e);
        }

        @Override // defpackage.oof
        public void onComplete() {
            bpf.cancel(this.d);
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            bpf.cancel(this.d);
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.e, s)) {
                this.e = s;
                this.a.onSubscribe(this);
                if (this.d.get() == null) {
                    this.b.subscribe(new d(this));
                    s.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.c, n);
            }
        }
    }

    public static final class d<T> implements u76<Object> {
        public final c<T> a;

        public d(c<T> parent) {
            this.a = parent;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.complete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.error(t);
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            this.a.c();
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            this.a.d(s);
        }
    }

    public l66(p1d<T> source, p1d<?> other, boolean emitLast) {
        this.b = source;
        this.c = other;
        this.d = emitLast;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        wie wieVar = new wie(s);
        if (this.d) {
            this.b.subscribe(new a(wieVar, this.c));
        } else {
            this.b.subscribe(new b(wieVar, this.c));
        }
    }
}
