package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class qeb<T, R> extends Observable<R> {
    public final Observable<T> a;
    public final fm6<? super T, ? extends o2f<? extends R>> b;
    public final boolean c;

    public static final class a<T, R> extends AtomicInteger implements vgb<T>, p84 {
        public static final C0612a<Object> F = new C0612a<>(null);
        private static final long serialVersionUID = -5402190102429853762L;
        public volatile boolean C;
        public final vgb<? super R> a;
        public final fm6<? super T, ? extends o2f<? extends R>> b;
        public final boolean c;
        public final nb0 d = new nb0();
        public final AtomicReference<C0612a<R>> e = new AtomicReference<>();
        public p84 f;
        public volatile boolean m;

        /* JADX INFO: renamed from: qeb$a$a, reason: collision with other inner class name */
        public static final class C0612a<R> extends AtomicReference<p84> implements m1f<R> {
            private static final long serialVersionUID = 8042919737683345351L;
            public final a<?, R> a;
            public volatile R b;

            public C0612a(a<?, R> aVar) {
                this.a = aVar;
            }

            public void a() {
                d94.dispose(this);
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.a.c(this, th);
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }

            @Override // defpackage.m1f
            public void onSuccess(R r) {
                this.b = r;
                this.a.b();
            }
        }

        public a(vgb<? super R> vgbVar, fm6<? super T, ? extends o2f<? extends R>> fm6Var, boolean z) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.c = z;
        }

        public void a() {
            AtomicReference<C0612a<R>> atomicReference = this.e;
            C0612a<Object> c0612a = F;
            C0612a<R> andSet = atomicReference.getAndSet((C0612a<R>) c0612a);
            if (andSet == null || andSet == c0612a) {
                return;
            }
            andSet.a();
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            vgb<? super R> vgbVar = this.a;
            nb0 nb0Var = this.d;
            AtomicReference<C0612a<R>> atomicReference = this.e;
            int iAddAndGet = 1;
            while (!this.C) {
                if (nb0Var.get() != null && !this.c) {
                    vgbVar.onError(nb0Var.terminate());
                    return;
                }
                boolean z = this.m;
                C0612a<R> c0612a = atomicReference.get();
                boolean z2 = c0612a == null;
                if (z && z2) {
                    Throwable thTerminate = nb0Var.terminate();
                    if (thTerminate != null) {
                        vgbVar.onError(thTerminate);
                        return;
                    } else {
                        vgbVar.onComplete();
                        return;
                    }
                }
                if (z2 || c0612a.b == null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    fra.a(atomicReference, c0612a, null);
                    vgbVar.onNext(c0612a.b);
                }
            }
        }

        public void c(C0612a<R> c0612a, Throwable th) {
            if (!fra.a(this.e, c0612a, null) || !this.d.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.c) {
                this.f.dispose();
                a();
            }
            b();
        }

        @Override // defpackage.p84
        public void dispose() {
            this.C = true;
            this.f.dispose();
            a();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.C;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.m = true;
            b();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.c) {
                a();
            }
            this.m = true;
            b();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            C0612a<R> c0612a;
            C0612a<R> c0612a2 = this.e.get();
            if (c0612a2 != null) {
                c0612a2.a();
            }
            try {
                o2f o2fVar = (o2f) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null SingleSource");
                C0612a c0612a3 = new C0612a(this);
                do {
                    c0612a = this.e.get();
                    if (c0612a == F) {
                        return;
                    }
                } while (!fra.a(this.e, c0612a, c0612a3));
                o2fVar.subscribe(c0612a3);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.f.dispose();
                this.e.getAndSet((C0612a<R>) F);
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

    public qeb(Observable<T> observable, fm6<? super T, ? extends o2f<? extends R>> fm6Var, boolean z) {
        this.a = observable;
        this.b = fm6Var;
        this.c = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        if (y3e.c(this.a, this.b, vgbVar)) {
            return;
        }
        this.a.subscribe(new a(vgbVar, this.b, this.c));
    }
}
