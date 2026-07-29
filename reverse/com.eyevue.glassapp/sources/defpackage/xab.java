package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xab<T> extends w3<T, T> {
    public final nw9<? extends T> b;

    public static final class a<T> extends AtomicInteger implements wgb<T>, o84 {
        public static final int H = 1;
        public static final int L = 2;
        private static final long serialVersionUID = -4592979584110982903L;
        public volatile boolean C;
        public volatile int F;
        public final wgb<? super T> a;
        public final AtomicReference<o84> b = new AtomicReference<>();
        public final C0769a<T> c = new C0769a<>(this);
        public final mb0 d = new mb0();
        public volatile ywe<T> e;
        public T f;
        public volatile boolean m;

        /* JADX INFO: renamed from: xab$a$a, reason: collision with other inner class name */
        public static final class C0769a<T> extends AtomicReference<o84> implements yv9<T> {
            private static final long serialVersionUID = -2935427570954647017L;
            public final a<T> a;

            public C0769a(a<T> parent) {
                this.a = parent;
            }

            @Override // defpackage.yv9
            public void onComplete() {
                this.a.d();
            }

            @Override // defpackage.yv9, defpackage.l1f
            public void onError(Throwable e) {
                this.a.e(e);
            }

            @Override // defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(T t) {
                this.a.f(t);
            }
        }

        public a(wgb<? super T> downstream) {
            this.a = downstream;
        }

        public void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

        public void b() {
            wgb<? super T> wgbVar = this.a;
            int iAddAndGet = 1;
            while (!this.m) {
                if (this.d.get() != null) {
                    this.f = null;
                    this.e = null;
                    this.d.tryTerminateConsumer(wgbVar);
                    return;
                }
                int i = this.F;
                if (i == 1) {
                    T t = this.f;
                    this.f = null;
                    this.F = 2;
                    wgbVar.onNext(t);
                    i = 2;
                }
                boolean z = this.C;
                ywe<T> yweVar = this.e;
                a06 a06VarPoll = yweVar != null ? yweVar.poll() : null;
                boolean z2 = a06VarPoll == null;
                if (z && z2 && i == 2) {
                    this.e = null;
                    wgbVar.onComplete();
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    wgbVar.onNext(a06VarPoll);
                }
            }
            this.f = null;
            this.e = null;
        }

        public ywe<T> c() {
            ywe<T> yweVar = this.e;
            if (yweVar != null) {
                return yweVar;
            }
            tcf tcfVar = new tcf(c4b.bufferSize());
            this.e = tcfVar;
            return tcfVar;
        }

        public void d() {
            this.F = 2;
            a();
        }

        @Override // defpackage.o84
        public void dispose() {
            this.m = true;
            c94.dispose(this.b);
            c94.dispose(this.c);
            this.d.tryTerminateAndReport();
            if (getAndIncrement() == 0) {
                this.e = null;
                this.f = null;
            }
        }

        public void e(Throwable ex) {
            if (this.d.tryAddThrowableOrReport(ex)) {
                c94.dispose(this.b);
                a();
            }
        }

        public void f(T value) {
            if (compareAndSet(0, 1)) {
                this.a.onNext(value);
                this.F = 2;
            } else {
                this.f = value;
                this.F = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.b.get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.C = true;
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable ex) {
            if (this.d.tryAddThrowableOrReport(ex)) {
                c94.dispose(this.c);
                a();
            }
        }

        @Override // defpackage.wgb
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

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.b, d);
        }
    }

    public xab(c4b<T> source, nw9<? extends T> other) {
        super(source);
        this.b = other;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        this.a.subscribe(aVar);
        this.b.subscribe(aVar.c);
    }
}
