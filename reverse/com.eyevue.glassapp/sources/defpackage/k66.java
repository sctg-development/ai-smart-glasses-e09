package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class k66<T> extends ww5<T> {
    public final p1d<T> b;
    public final p1d<?> c;
    public final boolean d;

    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = -3029755663834015785L;
        public final AtomicInteger f;
        public volatile boolean m;

        public a(oof<? super T> oofVar, p1d<?> p1dVar) {
            super(oofVar, p1dVar);
            this.f = new AtomicInteger();
        }

        @Override // k66.c
        public void a() {
            this.m = true;
            if (this.f.getAndIncrement() == 0) {
                b();
                this.a.onComplete();
            }
        }

        @Override // k66.c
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

        public b(oof<? super T> oofVar, p1d<?> p1dVar) {
            super(oofVar, p1dVar);
        }

        @Override // k66.c
        public void a() {
            this.a.onComplete();
        }

        @Override // k66.c
        public void c() {
            b();
        }
    }

    public static abstract class c<T> extends AtomicReference<T> implements v76<T>, vof {
        private static final long serialVersionUID = -3517602651313910099L;
        public final oof<? super T> a;
        public final p1d<?> b;
        public final AtomicLong c = new AtomicLong();
        public final AtomicReference<vof> d = new AtomicReference<>();
        public vof e;

        public c(oof<? super T> oofVar, p1d<?> p1dVar) {
            this.a = oofVar;
            this.b = p1dVar;
        }

        public abstract void a();

        public void b() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.c.get() != 0) {
                    this.a.onNext(andSet);
                    xm0.produced(this.c, 1L);
                } else {
                    cancel();
                    this.a.onError(new rfa("Couldn't emit value due to lack of requests!"));
                }
            }
        }

        public abstract void c();

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this.d);
            this.e.cancel();
        }

        public void complete() {
            this.e.cancel();
            a();
        }

        public void d(vof vofVar) {
            cpf.setOnce(this.d, vofVar, Long.MAX_VALUE);
        }

        public void error(Throwable th) {
            this.e.cancel();
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onComplete() {
            cpf.cancel(this.d);
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            cpf.cancel(this.d);
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.e, vofVar)) {
                this.e = vofVar;
                this.a.onSubscribe(this);
                if (this.d.get() == null) {
                    this.b.subscribe(new d(this));
                    vofVar.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.c, j);
            }
        }
    }

    public static final class d<T> implements v76<Object> {
        public final c<T> a;

        public d(c<T> cVar) {
            this.a = cVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.complete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.error(th);
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            this.a.c();
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            this.a.d(vofVar);
        }
    }

    public k66(p1d<T> p1dVar, p1d<?> p1dVar2, boolean z) {
        this.b = p1dVar;
        this.c = p1dVar2;
        this.d = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        vie vieVar = new vie(oofVar);
        if (this.d) {
            this.b.subscribe(new a(vieVar, this.c));
        } else {
            this.b.subscribe(new b(vieVar, this.c));
        }
    }
}
