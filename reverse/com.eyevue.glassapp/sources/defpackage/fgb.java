package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class fgb<T, B> extends x3<T, Observable<T>> {
    public final eeb<B> b;
    public final int c;

    public static final class a<T, B> extends j94<B> {
        public final b<T, B> b;
        public boolean c;

        public a(b<T, B> bVar) {
            this.b = bVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.b();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.b.c(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(B b) {
            if (this.c) {
                return;
            }
            this.b.d();
        }
    }

    public static final class b<T, B> extends AtomicInteger implements vgb<T>, p84, Runnable {
        public static final Object L = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        public volatile boolean F;
        public i1h<T> H;
        public final vgb<? super Observable<T>> a;
        public final int b;
        public final a<T, B> c = new a<>(this);
        public final AtomicReference<p84> d = new AtomicReference<>();
        public final AtomicInteger e = new AtomicInteger(1);
        public final cla<Object> f = new cla<>();
        public final nb0 m = new nb0();
        public final AtomicBoolean C = new AtomicBoolean();

        public b(vgb<? super Observable<T>> vgbVar, int i) {
            this.a = vgbVar;
            this.b = i;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            vgb<? super Observable<T>> vgbVar = this.a;
            cla<Object> claVar = this.f;
            nb0 nb0Var = this.m;
            int iAddAndGet = 1;
            while (this.e.get() != 0) {
                i1h<T> i1hVar = this.H;
                boolean z = this.F;
                if (z && nb0Var.get() != null) {
                    claVar.clear();
                    Throwable thTerminate = nb0Var.terminate();
                    if (i1hVar != null) {
                        this.H = null;
                        i1hVar.onError(thTerminate);
                    }
                    vgbVar.onError(thTerminate);
                    return;
                }
                Object objPoll = claVar.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    Throwable thTerminate2 = nb0Var.terminate();
                    if (thTerminate2 == null) {
                        if (i1hVar != null) {
                            this.H = null;
                            i1hVar.onComplete();
                        }
                        vgbVar.onComplete();
                        return;
                    }
                    if (i1hVar != null) {
                        this.H = null;
                        i1hVar.onError(thTerminate2);
                    }
                    vgbVar.onError(thTerminate2);
                    return;
                }
                if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != L) {
                    i1hVar.onNext((T) objPoll);
                } else {
                    if (i1hVar != null) {
                        this.H = null;
                        i1hVar.onComplete();
                    }
                    if (!this.C.get()) {
                        i1h<T> i1hVarCreate = i1h.create(this.b, this);
                        this.H = i1hVarCreate;
                        this.e.getAndIncrement();
                        vgbVar.onNext(i1hVarCreate);
                    }
                }
            }
            claVar.clear();
            this.H = null;
        }

        public void b() {
            d94.dispose(this.d);
            this.F = true;
            a();
        }

        public void c(Throwable th) {
            d94.dispose(this.d);
            if (!this.m.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.F = true;
                a();
            }
        }

        public void d() {
            this.f.offer(L);
            a();
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.C.compareAndSet(false, true)) {
                this.c.dispose();
                if (this.e.decrementAndGet() == 0) {
                    d94.dispose(this.d);
                }
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.C.get();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.c.dispose();
            this.F = true;
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.c.dispose();
            if (!this.m.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.F = true;
                a();
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.f.offer(t);
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this.d, p84Var)) {
                d();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.e.decrementAndGet() == 0) {
                d94.dispose(this.d);
            }
        }
    }

    public fgb(eeb<T> eebVar, eeb<B> eebVar2, int i) {
        super(eebVar);
        this.b = eebVar2;
        this.c = i;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Observable<T>> vgbVar) {
        b bVar = new b(vgbVar, this.c);
        vgbVar.onSubscribe(bVar);
        this.b.subscribe(bVar.c);
        this.a.subscribe(bVar);
    }
}
