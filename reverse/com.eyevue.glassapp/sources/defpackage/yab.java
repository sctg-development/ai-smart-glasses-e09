package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class yab<T> extends x3<T, T> {
    public final o2f<? extends T> b;

    public static final class a<T> extends AtomicInteger implements vgb<T>, p84 {
        public static final int H = 1;
        public static final int L = 2;
        private static final long serialVersionUID = -4592979584110982903L;
        public volatile boolean C;
        public volatile int F;
        public final vgb<? super T> a;
        public final AtomicReference<p84> b = new AtomicReference<>();
        public final C0797a<T> c = new C0797a<>(this);
        public final nb0 d = new nb0();
        public volatile zwe<T> e;
        public T f;
        public volatile boolean m;

        /* JADX INFO: renamed from: yab$a$a, reason: collision with other inner class name */
        public static final class C0797a<T> extends AtomicReference<p84> implements m1f<T> {
            private static final long serialVersionUID = -2935427570954647017L;
            public final a<T> a;

            public C0797a(a<T> aVar) {
                this.a = aVar;
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.a.d(th);
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }

            @Override // defpackage.m1f
            public void onSuccess(T t) {
                this.a.e(t);
            }
        }

        public a(vgb<? super T> vgbVar) {
            this.a = vgbVar;
        }

        public void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

        public void b() {
            vgb<? super T> vgbVar = this.a;
            int iAddAndGet = 1;
            while (!this.m) {
                if (this.d.get() != null) {
                    this.f = null;
                    this.e = null;
                    vgbVar.onError(this.d.terminate());
                    return;
                }
                int i = this.F;
                if (i == 1) {
                    T t = this.f;
                    this.f = null;
                    this.F = 2;
                    vgbVar.onNext(t);
                    i = 2;
                }
                boolean z = this.C;
                zwe<T> zweVar = this.e;
                a06 a06VarPoll = zweVar != null ? zweVar.poll() : null;
                boolean z2 = a06VarPoll == null;
                if (z && z2 && i == 2) {
                    this.e = null;
                    vgbVar.onComplete();
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    vgbVar.onNext(a06VarPoll);
                }
            }
            this.f = null;
            this.e = null;
        }

        public zwe<T> c() {
            zwe<T> zweVar = this.e;
            if (zweVar != null) {
                return zweVar;
            }
            ucf ucfVar = new ucf(Observable.bufferSize());
            this.e = ucfVar;
            return ucfVar;
        }

        public void d(Throwable th) {
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
            } else {
                d94.dispose(this.b);
                a();
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.m = true;
            d94.dispose(this.b);
            d94.dispose(this.c);
            if (getAndIncrement() == 0) {
                this.e = null;
                this.f = null;
            }
        }

        public void e(T t) {
            if (compareAndSet(0, 1)) {
                this.a.onNext(t);
                this.F = 2;
            } else {
                this.f = t;
                this.F = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.b.get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.C = true;
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
            } else {
                d94.dispose(this.c);
                a();
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (compareAndSet(0, 1)) {
                this.a.onNext(t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                c().offer(t);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.b, p84Var);
        }
    }

    public yab(Observable<T> observable, o2f<? extends T> o2fVar) {
        super(observable);
        this.b = o2fVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        a aVar = new a(vgbVar);
        vgbVar.onSubscribe(aVar);
        this.a.subscribe(aVar);
        this.b.subscribe(aVar.c);
    }
}
