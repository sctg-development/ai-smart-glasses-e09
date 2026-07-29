package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class jgb<T, B> extends x3<T, Observable<T>> {
    public final Callable<? extends eeb<B>> b;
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
            this.b.c();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.b.d(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(B b) {
            if (this.c) {
                return;
            }
            this.c = true;
            dispose();
            this.b.e(this);
        }
    }

    public static final class b<T, B> extends AtomicInteger implements vgb<T>, p84, Runnable {
        public static final a<Object, Object> M = new a<>(null);
        public static final Object N = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        public final Callable<? extends eeb<B>> C;
        public p84 F;
        public volatile boolean H;
        public i1h<T> L;
        public final vgb<? super Observable<T>> a;
        public final int b;
        public final AtomicReference<a<T, B>> c = new AtomicReference<>();
        public final AtomicInteger d = new AtomicInteger(1);
        public final cla<Object> e = new cla<>();
        public final nb0 f = new nb0();
        public final AtomicBoolean m = new AtomicBoolean();

        public b(vgb<? super Observable<T>> vgbVar, int i, Callable<? extends eeb<B>> callable) {
            this.a = vgbVar;
            this.b = i;
            this.C = callable;
        }

        public void a() {
            AtomicReference<a<T, B>> atomicReference = this.c;
            a<Object, Object> aVar = M;
            a<T, B> andSet = atomicReference.getAndSet((a<T, B>) aVar);
            if (andSet == null || andSet == aVar) {
                return;
            }
            andSet.dispose();
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            vgb<? super Observable<T>> vgbVar = this.a;
            cla<Object> claVar = this.e;
            nb0 nb0Var = this.f;
            int iAddAndGet = 1;
            while (this.d.get() != 0) {
                i1h<T> i1hVar = this.L;
                boolean z = this.H;
                if (z && nb0Var.get() != null) {
                    claVar.clear();
                    Throwable thTerminate = nb0Var.terminate();
                    if (i1hVar != null) {
                        this.L = null;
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
                            this.L = null;
                            i1hVar.onComplete();
                        }
                        vgbVar.onComplete();
                        return;
                    }
                    if (i1hVar != null) {
                        this.L = null;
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
                } else if (objPoll != N) {
                    i1hVar.onNext((T) objPoll);
                } else {
                    if (i1hVar != null) {
                        this.L = null;
                        i1hVar.onComplete();
                    }
                    if (!this.m.get()) {
                        i1h<T> i1hVarCreate = i1h.create(this.b, this);
                        this.L = i1hVarCreate;
                        this.d.getAndIncrement();
                        try {
                            eeb eebVar = (eeb) d3b.requireNonNull(this.C.call(), "The other Callable returned a null ObservableSource");
                            a aVar = new a(this);
                            if (fra.a(this.c, null, aVar)) {
                                eebVar.subscribe(aVar);
                                vgbVar.onNext(i1hVarCreate);
                            }
                        } catch (Throwable th) {
                            ez4.throwIfFatal(th);
                            nb0Var.addThrowable(th);
                            this.H = true;
                        }
                    }
                }
            }
            claVar.clear();
            this.L = null;
        }

        public void c() {
            this.F.dispose();
            this.H = true;
            b();
        }

        public void d(Throwable th) {
            this.F.dispose();
            if (!this.f.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.H = true;
                b();
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.m.compareAndSet(false, true)) {
                a();
                if (this.d.decrementAndGet() == 0) {
                    this.F.dispose();
                }
            }
        }

        public void e(a<T, B> aVar) {
            fra.a(this.c, aVar, null);
            this.e.offer(N);
            b();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.m.get();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            a();
            this.H = true;
            b();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            a();
            if (!this.f.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.H = true;
                b();
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.e.offer(t);
            b();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.F, p84Var)) {
                this.F = p84Var;
                this.a.onSubscribe(this);
                this.e.offer(N);
                b();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.d.decrementAndGet() == 0) {
                this.F.dispose();
            }
        }
    }

    public jgb(eeb<T> eebVar, Callable<? extends eeb<B>> callable, int i) {
        super(eebVar);
        this.b = callable;
        this.c = i;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Observable<T>> vgbVar) {
        this.a.subscribe(new b(vgbVar, this.c, this.b));
    }
}
